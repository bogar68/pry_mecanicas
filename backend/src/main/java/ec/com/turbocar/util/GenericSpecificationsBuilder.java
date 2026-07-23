package ec.com.turbocar.util;

import org.springframework.data.jpa.domain.Specification;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/**
 * Construye Specification<T> dinamicas a partir de un parametro "search" con formato:
 *   campo:valor       -> igualdad exacta (equals)
 *   campo~valor       -> LIKE (contains, case-insensitive)
 *   campo>valor       -> mayor que
 *   campo>=valor      -> mayor o igual
 *   campo<valor       -> menor que
 *   campo<=valor      -> menor o igual
 *   campo!valor       -> distinto de
 * Multiples criterios se combinan con coma. Ejemplo:
 *   search=nombre~juan,estado:ACTIVO,fechaCreacion>=2024-01-01
 * Soporta propiedades anidadas con punto, ej: cliente.numeroIdentificacion:1234567890
 */
public final class GenericSpecificationsBuilder<T> {

    private static final Pattern CRITERIA_PATTERN =
            Pattern.compile("(\\w+(?:\\.\\w+)*)(:|~|>=|<=|>|<|!)(.+)");

    private final List<SearchCriteria> params = new ArrayList<>();

    public GenericSpecificationsBuilder<T> withSearch(String search) {
        if (search == null || search.isBlank()) {
            return this;
        }
        for (String part : search.split(",")) {
            Matcher matcher = CRITERIA_PATTERN.matcher(part.trim());
            if (matcher.matches()) {
                String key = matcher.group(1);
                SearchOperator operator = SearchOperator.fromSymbol(matcher.group(2));
                String value = matcher.group(3);
                params.add(new SearchCriteria(key, operator, value));
            }
        }
        return this;
    }

    public Specification<T> build() {
        if (params.isEmpty()) {
            return null;
        }
        Specification<T> result = new GenericSpecification<>(params.get(0));
        for (int i = 1; i < params.size(); i++) {
            result = Specification.where(result).and(new GenericSpecification<>(params.get(i)));
        }
        return result;
    }

    static Object castValue(String value, Class<?> type) {
        if (type.equals(Integer.class) || type.equals(int.class)) {
            return Integer.parseInt(value);
        }
        if (type.equals(Long.class) || type.equals(long.class)) {
            return Long.parseLong(value);
        }
        if (type.equals(BigDecimal.class)) {
            return new BigDecimal(value);
        }
        if (type.equals(LocalDate.class)) {
            return LocalDate.parse(value);
        }
        if (type.equals(LocalDateTime.class)) {
            return LocalDateTime.parse(value);
        }
        if (type.equals(Boolean.class) || type.equals(boolean.class)) {
            return Boolean.parseBoolean(value);
        }
        return value;
    }
}

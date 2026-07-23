package ec.com.turbocar.util;

import jakarta.persistence.criteria.CriteriaBuilder;
import jakarta.persistence.criteria.CriteriaQuery;
import jakarta.persistence.criteria.Path;
import jakarta.persistence.criteria.Predicate;
import org.springframework.data.jpa.domain.Specification;

@SuppressWarnings({"unchecked", "rawtypes"})
public class GenericSpecification<T> implements Specification<T> {

    private final SearchCriteria criteria;

    public GenericSpecification(SearchCriteria criteria) {
        this.criteria = criteria;
    }

    @Override
    public Predicate toPredicate(jakarta.persistence.criteria.Root<T> root, CriteriaQuery<?> query, CriteriaBuilder cb) {
        Path<?> path = resolvePath(root, criteria.getKey());
        Class<?> javaType = path.getJavaType();
        String rawValue = criteria.getValue();

        switch (criteria.getOperator()) {
            case LIKE:
                return cb.like(cb.lower((Path<String>) path), "%" + rawValue.toLowerCase() + "%");
            case EQUALS: {
                Object value = GenericSpecificationsBuilder.castValue(rawValue, javaType);
                return cb.equal(path, value);
            }
            case NOT_EQUAL: {
                Object value = GenericSpecificationsBuilder.castValue(rawValue, javaType);
                return cb.notEqual(path, value);
            }
            case GREATER_THAN: {
                Comparable value = (Comparable) GenericSpecificationsBuilder.castValue(rawValue, javaType);
                return cb.greaterThan((Path<Comparable>) path, value);
            }
            case GREATER_THAN_EQUAL: {
                Comparable value = (Comparable) GenericSpecificationsBuilder.castValue(rawValue, javaType);
                return cb.greaterThanOrEqualTo((Path<Comparable>) path, value);
            }
            case LESS_THAN: {
                Comparable value = (Comparable) GenericSpecificationsBuilder.castValue(rawValue, javaType);
                return cb.lessThan((Path<Comparable>) path, value);
            }
            case LESS_THAN_EQUAL: {
                Comparable value = (Comparable) GenericSpecificationsBuilder.castValue(rawValue, javaType);
                return cb.lessThanOrEqualTo((Path<Comparable>) path, value);
            }
            default:
                throw new IllegalArgumentException("Operador no soportado: " + criteria.getOperator());
        }
    }

    private Path<?> resolvePath(jakarta.persistence.criteria.Root<T> root, String key) {
        String[] parts = key.split("\\.");
        Path<?> path = root.get(parts[0]);
        for (int i = 1; i < parts.length; i++) {
            path = path.get(parts[i]);
        }
        return path;
    }
}

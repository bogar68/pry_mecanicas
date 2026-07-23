package ec.com.turbocar.util;

public enum SearchOperator {
    EQUALS(":"),
    LIKE("~"),
    GREATER_THAN(">"),
    GREATER_THAN_EQUAL(">="),
    LESS_THAN("<"),
    LESS_THAN_EQUAL("<="),
    NOT_EQUAL("!");

    private final String symbol;

    SearchOperator(String symbol) {
        this.symbol = symbol;
    }

    public String getSymbol() {
        return symbol;
    }

    public static SearchOperator fromSymbol(String symbol) {
        for (SearchOperator op : values()) {
            if (op.symbol.equals(symbol)) {
                return op;
            }
        }
        throw new IllegalArgumentException("Operador de busqueda no soportado: " + symbol);
    }
}

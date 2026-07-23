package ec.com.turbocar.util;

public class SearchCriteria {

    private final String key;
    private final SearchOperator operator;
    private final String value;

    public SearchCriteria(String key, SearchOperator operator, String value) {
        this.key = key;
        this.operator = operator;
        this.value = value;
    }

    public String getKey() {
        return key;
    }

    public SearchOperator getOperator() {
        return operator;
    }

    public String getValue() {
        return value;
    }
}

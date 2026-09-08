import java.time.LocalDate;

public class SearchCondition {
    private SearchType type;
    private Object value;

    public SearchType getType() {
        return type;
    }

    public Object getValue() {
        return value;
    }

    public LocalDate getDate() {
        return (LocalDate) value;
    }

    public String getCategory() {
        return (String) value;
    }
}

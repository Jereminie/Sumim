import java.time.LocalDate;
import java.time.format.DateTimeParseException;
import java.time.format.DateTimeFormatter;
import java.util.List;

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

    public SearchCondition(String input) {
        input = input.trim();
        List<DateTimeFormatter> formats = List.of(
            DateTimeFormatter.ISO_LOCAL_DATE,
            DateTimeFormatter.ofPattern("uuuu/M/d"),
            DateTimeFormatter.ofPattern("uuuu.M.d"),
            DateTimeFormatter.ofPattern("uuuuMMdd"),
            DateTimeFormatter.ofPattern("uuuu년 M월 d일")
        );

        for (DateTimeFormatter format : formats) {
            try {
                this.type = SearchType.DATE;
                this.value = LocalDate.parse(input, format);
                return;
            } catch (DateTimeParseException ignored) {
                // Try the next supported date format.
            }
        }

        this.type = SearchType.CATEGORY;
        this.value = input;
    }
}

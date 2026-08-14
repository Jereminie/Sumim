import java.time.LocalDate;

public class Expense {
    private LocalDate currentDate;
    private int amount;
    private String category;
    private String memo;

    public Expense(LocalDate currentDate, int amount, String category, String memo) {
        this.currentDate = currentDate;
        this.amount = amount;
        this.category = category;
        this.memo = memo;
    }
}

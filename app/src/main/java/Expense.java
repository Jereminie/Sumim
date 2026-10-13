import java.time.LocalDate;

public class Expense {
    private LocalDate date;
    private int amount;
    private String category;
    private String memo;


    public LocalDate getDate() {
        return date;
    }
    public int getAmount() {
        return amount;
    }
    public String getCategory() {
        return category;
    }
    public String getMemo() {
        return memo;
    }

    public void setDate(LocalDate date) {
        this.date = date;
    }
    public void setAmount(int amount) {
        this.amount = amount;
    }
    public void setCategory(String category) {
        this.category = category;
    }
    public void setMemo(String memo) {
        this.memo = memo;
    }

    public Expense(LocalDate date, int amount, String category, String memo) {
        this.date = date;
        this.amount = amount;
        this.category = category;
        this.memo = memo;
    }

    public Expense() {}

    @Override
    public String toString() {
        return "날짜: " + date
            + ", 금액: " + amount
            + ", 카테고리: " + category
            + ", 메모: " + memo;
    }
}

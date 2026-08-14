import java.time.LocalDate;

public class Expense {
    private LocalDate currentDate;
    private int amount;
    private String category;
    private String memo;


    public LocalDate getDate() {
        return currentDate;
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
        currentDate = date;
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
}

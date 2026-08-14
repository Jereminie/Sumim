import java.time.LocalDate;

public class App {
    public static void main(String[] args) {
        Expense expense = new Expense(LocalDate.now(), 5000, "cafe", "americano");
    }
}

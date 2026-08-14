import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public class ExpenseBook {
    public List<Expense> expenseBook = new ArrayList<>();

    public void addExpense(Expense expense) {
        expenseBook.add(expense);
    }

    public void getExpense(LocalDate date) {
        for (Expense expense : expenseBook) {
            if (expense.getDate().equals(date)) {
                System.out.println(expense.getDate());
                System.out.println(expense.getAmount());
                System.out.println(expense.getCategory());
                System.out.println(expense.getMemo());
            }
        }
    }
}

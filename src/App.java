import java.time.LocalDate;
import java.util.Scanner;

public class App {
    public static void main(String[] args) {
        Expense expense = new Expense();

        Scanner scanner = new Scanner(System.in);
        
        LocalDate date = LocalDate.now();
        int amount = scanner.nextInt();
        String category = scanner.next();
        String memo = scanner.next();

        expense.setDate(date);
        expense.setAmount(amount);
        expense.setCategory(category);
        expense.setMemo(memo);

        scanner.close();

        ExpenseBook expenseBook = new ExpenseBook();
        expenseBook.addExpense(expense);
        
        
    }
}

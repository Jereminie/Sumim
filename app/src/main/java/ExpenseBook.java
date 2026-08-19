import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public class ExpenseBook {
    public List<Expense> expenseBook = new ArrayList<>();

    public void addExpense(Expense expense) {
        expenseBook.add(expense);
    }

    public void getExpenseByDate(LocalDate date) {      //하루 지출 내역 조회
        for (Expense expense : expenseBook) {
            if (date.equals(expense.getDate())) {
                System.out.println(expense.getAmount());
                System.out.println(expense.getCategory());
            }
        }
    }

    public int calculateDailyExpense(LocalDate date) {      // 날짜별 지출 합계 조회
        int sum = 0;
        for (Expense expense : expenseBook) {
            if (date.equals(expense.getDate())) {
                sum += expense.getAmount();
            }
        }
        return sum;
    }

    public int calculateMonthlyExpense(LocalDate date) {    // 월별 지출 합계 조회
        int sum = 0;
        int month = date.getMonthValue();
        for (Expense expense : expenseBook) {
            if (expense.getDate().getMonthValue() == month) {
                sum += expense.getAmount();
            }
        }
        return sum;
    }

    public int calculateYearlyExpense(LocalDate date) {    // 연도별 지출 합계 조회
        int sum = 0;
        int year = date.getYear();
        for (Expense expense : expenseBook) {
            if (expense.getDate().getYear() == year) {
                sum += expense.getAmount();
            }
        }
        return sum;
    }
}
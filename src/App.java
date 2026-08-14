import java.time.LocalDate;
import java.time.format.DateTimeParseException;
import java.util.Scanner;

public class App {
    public static void main(String[] args) {
        App app = new App();
        app.setExpense();
        ExpenseBook expenseBook = new ExpenseBook();
    }

    public void setExpense() {
        Expense expense = new Expense();

        LocalDate date;
        int amount;
        String category;
        String memo;

        Scanner scanner = new Scanner(System.in);
        
        while (true) { 
            try {
                System.out.println("날짜: ");
                String inputDate = scanner.nextLine();
                if (inputDate.isEmpty()) {
                    date = LocalDate.now();
                    break;
                } else {
                    date = LocalDate.parse(inputDate);
                    break;
                }
            } catch (DateTimeParseException e) {
            System.out.println("잘못된 날짜");
            }
        }
        
        
        while (true) { 
            System.out.println("가격: ");
            if (!scanner.hasNextInt()) {
                System.out.println("가격은 숫자로 입력하세요.");
                scanner.next();
                continue;
            }
            amount = scanner.nextInt();
            break;
        }
        
        
        // try {
        //     System.out.println("카테고리: ");
        //     category = scanner.next();
        // } catch (InputMismatchException e) {
        //     System.out.println("잘못된 입력");
        // }
        while (true) {System.out.println("카테고리: ");
            if (!scanner.hasNext()) {
                System.out.println("잘못된 입력");
            }
            category = scanner.next();
            break;
        }
        
        
        // try {
        //     System.out.println("메모: ");
        //     memo = scanner.next();
        // } catch (InputMismatchException e) {
        //     System.out.println("잘못된 입력");
        // }

        while (true) {System.out.println("메모: ");
            if (!scanner.hasNext()) {
                System.out.println("잘못된 입력");
            }
            memo = scanner.nextLine();
            break;
        }

        expense.setDate(date);
        expense.setAmount(amount);
        expense.setCategory(category);
        expense.setMemo(memo);

        scanner.close();

        
        //expenseBook.addExpense(expense);
    }
}

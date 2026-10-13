import java.time.LocalDate;
import java.time.format.DateTimeParseException;
import java.util.ArrayList;
import java.util.InputMismatchException;
import java.util.Scanner;

public class App {
    public static void main(String[] args) {
        App app = new App();
        //app.setExpense();
        ExpenseBook expenseBook = new ExpenseBook();
        Scanner scanner = new Scanner(System.in);
        Database database = new Database();

        while (true) { 
            System.out.println("""
                원하시는 내용을 선택해주세요.
                1. 지출 등록
                2. 지출 확인
                3. 소비 실험
                4. 종료
            """);

            
            try {
                int choice = scanner.nextInt();
                scanner.nextLine();
                
                switch(choice) {
                    case 1:
                        app.setExpense(scanner, expenseBook, database);
                        break;
                    case 2:
                        app.checkExpense(scanner, expenseBook, database);
                        break;
                    case 3:
                        System.out.println("소비 실험 기능은 아직 준비 중입니다.");
                        break;
                    case 4:
                        System.out.println("종료합니다.");
                        System.exit(0);
                    default:
                        System.out.println("잘못된 입력입니다.1");
                }
            } catch (InputMismatchException e) {
                System.out.println("잘못된 입력입니다.2");
                scanner.nextLine();
            }
        }
    }

    public void setExpense(Scanner scanner, ExpenseBook expenseBook, Database database) {
        Expense expense = new Expense();

        LocalDate date;
        int amount;
        String category;
        String memo;
        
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
            scanner.nextLine();
            break;
        }
        
        // try {
        //     System.out.println("카테고리: ");
        //     category = scanner.next();
        // } catch (InputMismatchException e) {
        //     System.out.println("잘못된 입력");
        // }
        System.out.println("카테고리: ");
        category = scanner.nextLine();
        
        // try {
        //     System.out.println("메모: ");
        //     memo = scanner.next();
        // } catch (InputMismatchException e) {
        //     System.out.println("잘못된 입력");
        // }

        System.out.println("메모: ");
        memo = scanner.nextLine();

        expense.setDate(date);
        expense.setAmount(amount);
        expense.setCategory(category);
        expense.setMemo(memo);

        expenseBook.addExpense(expense);                            //지출을 List에 저장

        database.addExpenseToDB(date, amount, category, memo);     //지출을 SQL에 저장
        System.out.println("지출이 입력되었습니다.");
    }

    public void checkExpense(Scanner scanner, ExpenseBook expenseBook, Database database) {
        System.out.println("날짜 혹은 카테고리를 입력해주세요.");
        
        String input = scanner.nextLine();

        SearchCondition condition = new SearchCondition(input);
        
        ArrayList<Expense> result = database.searchExpense(condition);
        
        for (Expense expense : result) {
            System.out.println(expense);
        }
        //System.out.println("checkexpense");
        // System.out.println("날짜를 입력하세요.");
        // LocalDate date = LocalDate.parse(scanner.nextLine());
        
    }

}

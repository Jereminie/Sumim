import java.time.LocalDate;
import java.time.format.DateTimeParseException;
import java.util.InputMismatchException;
import java.util.Scanner;

public class App {
    public static void main(String[] args) {
        App app = new App();
        //app.setExpense();
        ExpenseBook expenseBook = new ExpenseBook();
        Scanner scanner = new Scanner(System.in);

        while (true) { 
            System.out.println("""
                원하시는 내용을 선택해주세요.
                1. 지출 등록
                2. 지출 확인
                3. 소비패턴 분석
                4. 종료
            """);

            
            try {
                int choice = scanner.nextInt();
                scanner.nextLine();
                
                switch(choice) {
                    case 1:
                        app.setExpense(scanner, expenseBook);
                        break;
                    case 2:
                        app.checkExpense(scanner, expenseBook);
                        break;
                    case 3:
                        app.analyzeExpense();
                        break;
                    case 4:
                        System.out.println("종료합니다.");
                        System.exit(0);
                    default:
                        System.out.println("잘못된 입력입니다.1");
                }
            } catch (InputMismatchException e) {
                System.out.println("잘못된 입력입니다.2");
            }
                
                
            // if (scanner.nextInt() == 1) {
            //     app.setExpense();
            // } else if (scanner.nextInt() == 2) {
            //     app.checkExpense();
            // } else if (scanner.nextInt() == 3) {
            //     app.analyzeExpense();
            // } else if (scanner.nextInt() == 4) {
            //     System.out.println("종료합니다.");
            //     break;
            // }
        }
    }

    public void setExpense(Scanner scanner, ExpenseBook expenseBook) {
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
            //System.out.println(amount);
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
            category = scanner.nextLine();
            scanner.nextLine();     //enter 소비
            //System.out.println(category);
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
            //System.out.println(memo);
            break;
        }

        expense.setDate(date);
        expense.setAmount(amount);
        expense.setCategory(category);
        expense.setMemo(memo);

        expenseBook.addExpense(expense);
        System.out.println("지출이 입력되었습니다.");
    }

    public void checkExpense(Scanner scanner, ExpenseBook expenseBook) {
        LocalDate date;
        //System.out.println("checkexpense");
        // System.out.println("날짜를 입력하세요.");
        // LocalDate date = LocalDate.parse(scanner.nextLine());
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
        expenseBook.getExpense(date);
    }

    public void analyzeExpense() {
        //System.out.println("analyzeExpense");
        
    }
}

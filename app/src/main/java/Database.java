import java.sql.Connection;
import java.sql.Date;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.time.LocalDate;
import java.util.ArrayList;

public class Database {
    private Connection connection;
    private ResultSet rs;
    public static void main(String[] args) {
    }

    public Database() {
        try {
            String url = "jdbc:mysql://localhost:3306/sumim";
            String username = "root";
            String password = System.getenv("DB_PASSWORD");

            connection = DriverManager.getConnection(
                url,
                username,
                password
            );
        } catch (SQLException e) {
            System.out.println("SQL 연결에 실패했거나 SQL문이 틀렸습니다.4");
            System.out.println(e.getMessage());
            e.printStackTrace();
        }
    }


    public void addExpenseToDB(LocalDate date, int amount, String category, String memo) {
        String sql = """
                INSERT INTO expenses (date, amount, category, memo)
                VALUES(?, ?, ?, ?)
            """;

        try (PreparedStatement pstmt = connection.prepareStatement(sql)) {
            pstmt.setDate(1, Date.valueOf(date));
            pstmt.setInt(2, amount);
            pstmt.setString(3, category);
            pstmt.setString(4, memo);

            pstmt.executeUpdate();
        } catch (SQLException e) {
            System.out.println("SQL 연결에 실패했거나 SQL문이 틀렸습니다.3");
            System.out.println(e.getMessage());
            e.printStackTrace();
        }
    }

    public ArrayList<Expense> searchExpense(SearchCondition condition) {
        ArrayList<Expense> expenses = new ArrayList<>();

        if (condition.getType() == SearchType.DATE) {
            String sql = """
                    SELECT * FROM expenses
                    WHERE date = ?;
                    """;
            try (PreparedStatement pstmt = connection.prepareStatement(sql)) {
                pstmt.setDate(1, Date.valueOf(condition.getDate()));

                rs = pstmt.executeQuery();

                while (rs.next()) {
                    Expense expense = new Expense(
                        rs.getDate("date").toLocalDate(),
                        rs.getInt("amount"),
                        rs.getString("category"),
                        rs.getString("memo")
                    );
                    expenses.add(expense);
                }
                return expenses;
            } catch (SQLException e) {
                System.out.println("SQL 연결에 실패했거나 SQL문이 틀렸습니다.1");
                System.out.println(e.getMessage());
                return expenses;
            }


        } else if (condition.getType() == SearchType.CATEGORY) {
            String sql = """
                    SELECT * FROM expenses
                    WHERE category = ?;
                    """;
            try (PreparedStatement pstmt = connection.prepareStatement(sql)) {
                pstmt.setString(1, condition.getCategory());

                rs = pstmt.executeQuery();

                while (rs.next()) {
                    Expense expense = new Expense(
                        rs.getDate("date").toLocalDate(),
                        rs.getInt("amount"),
                        rs.getString("category"),
                        rs.getString("memo")
                    );
                    expenses.add(expense);
                }
                return expenses;
            } catch (SQLException e) {
                System.out.println("SQL 연결에 실패했거나 SQL문이 틀렸습니다.2");
                System.out.println(e.getMessage());
                e.printStackTrace();
                return expenses;
            }
        }

        return expenses;
    }
}

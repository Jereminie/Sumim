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
    private ResultSet re;
    private PreparedStatement pstmt;
    public static void main(String[] args) {

    }

    public Database() {
        try {
            String url = "jdbc:mysql://localhost:3306/sumim";
            String username = "root";
            String password = "alswjdcjs853**";

            connection = DriverManager.getConnection(
                url,
                username,
                password
            );
        } catch (SQLException e) {
            System.out.println("SQL 연결에 실패했거나 SQL문이 틀렸습니다.");
            e.printStackTrace();
        }
    }



    public void addExpenseToDB(LocalDate date, int amount, String category, String memo) {
        String sql = """
                INSERT INTO expense (date, amount, category, memo)
                VALUES(?, ?, ?, ?)
            """;

        try(pstmt = connection.prepareStatement(sql)) {
                pstmt.setDate(1, Date.valueOf(date));
                pstmt.setInt(2, amount);
                pstmt.setString(3, category);
                pstmt.setString(4, memo);

        pstmt.executeUpdate();
        }
        

        catch (SQLException e) {
            System.out.println("MySQL 연결 실패");
            e.printStackTrace();
    }

    public ArrayList<Expense> searchExpense(SearchCondition condition) {
        if (condition.getType() == SearchType.DATE) {
            String sql = """
                    SELECT * FROM expense
                    WHERE date = ?;
                    """;
            try (pstmt = connection.prepareStatement(sql)) {

            }
        } else if (condition.getType() == SearchType.CATEGORY) {
            String sql = """
                    SELECT * FROM expense
                    WHERE category = ?;
                    """;
        }
    }
}

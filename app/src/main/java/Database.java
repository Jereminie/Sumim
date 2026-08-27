import java.sql.Connection;
import java.sql.Date;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import java.time.LocalDate;

public class Database {
    // public static void main(String[] args) {
    //     String url = "jdbc:mysql://localhost:3306/sumim";
    //     String username = "root";
    //     String password = "alswjdcjs853**";

    //     try {
    //         Connection connection = DriverManager.getConnection(
    //             url,
    //             username,
    //             password
    //         );
    //         System.out.println("MySQL 연결 성공");
    //     } catch (SQLException e) {
    //         System.out.println("MySQL 연결 실패");
    //         e.printStackTrace();
    //     }
    // }

    public void addExpenseToDB(LocalDate date, int amount, String category, String memo) {
        String url = "jdbc:mysql://localhost:3306/sumim";
        String username = "root";
        String password = "alswjdcjs853**";

        String sql = """
                INSERT INTO expense (date, amount, category, memo)
                VALUES(?, ?, ?, ?)
            """;

        try (
            Connection connection = DriverManager.getConnection(
                url,
                username,
                password
            );

            PreparedStatement pstmt = connection.prepareStatement(sql);
        ){
            // String sql = """
            //     INSERT INTO expense (date, amount, category, memo)
            //     VALUES(?, ?, ?, ?)
            // """;

            pstmt.setDate(1, Date.valueOf(date));
            pstmt.setInt(2, amount);
            pstmt.setString(3, category);
            pstmt.setString(4, memo);

            pstmt.executeUpdate();

        } catch (SQLException e) {
            System.out.println("MySQL 연결 실패");
            e.printStackTrace();
        }
    }

    public void searchExpenseInSQL() {
        
    }
}

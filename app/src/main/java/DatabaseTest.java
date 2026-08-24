import java.sql.Connection;
import java.sql.Driver;
import java.sql.DriverManager;
import java.sql.SQLException;

public class DatabaseTest {
    public static void main(String[] args) {
        String url = "jdbc:mysql://localhost:3306/sumim";
        String username = "root";
        String password = "alswjdcjs853**";

        try {
            Connection connection = DriverManager.getConnection(
                url,
                username,
                password
            );
            System.out.println("MySQL 연결 성공");
        } catch (SQLException e) {
            System.out.println("MySQL 연결 실패");
            e.printStackTrace();
        }
    }
}

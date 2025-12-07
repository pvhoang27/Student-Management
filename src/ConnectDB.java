import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class ConnectDB {
    
    // Thông tin kết nối (Bạn kiểm tra lại mật khẩu MySQL của bạn nhé)
    // Nếu cài XAMPP mặc định thì user là "root", pass để trống ""
    // Nếu cài MySQL Workbench riêng thì pass thường là cái bạn đặt lúc cài
    static final String DB_URL = "jdbc:mysql://localhost:3306/student_db";
    static final String USER = "root"; 
    static final String PASS = "***REMOVED***"; // <-- Điền mật khẩu MySQL của bạn vào đây (nếu có)

    public static Connection getConnection() {
        Connection conn = null;
        try {
            // Gọi người vận chuyển ra
            Class.forName("com.mysql.cj.jdbc.Driver");
            
            // Bắt đầu kết nối
            conn = DriverManager.getConnection(DB_URL, USER, PASS);
            System.out.println("Kết nối thành công! 🟢");
        } catch (Exception ex) {
            System.out.println("Kết nối thất bại! 🔴");
            ex.printStackTrace();
        }
        return conn;
    }

    // Hàm main để chạy thử luôn
    public static void main(String[] args) {
        getConnection();
    }
}
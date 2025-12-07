import java.sql.*;
import java.util.Scanner;
import java.io.PrintStream;
import java.nio.charset.StandardCharsets;

public class StudentManager {

    // --- CẤU HÌNH DATABASE (Bạn sửa lại cho đúng với máy bạn nhé) ---
    static final String DB_URL = "jdbc:mysql://localhost:3306/student_db"; // Tên database của bạn
    static final String USER = "root";
    static final String PASS = "***REMOVED***"; // Điền mật khẩu MySQL của bạn vào đây

    public static void main(String[] args) {
        // Sửa lỗi hiển thị tiếng Việt trên Console
        try {
            System.setOut(new PrintStream(System.out, true, StandardCharsets.UTF_8.name()));
        } catch (Exception e) {
            e.printStackTrace();
        }

        Scanner scanner = new Scanner(System.in);
        Connection conn = getConnection();

        if (conn == null) {
            System.out.println("Không thể kết nối Database. Vui lòng kiểm tra lại code!");
            return;
        }

        // Vòng lặp Menu chính
        while (true) {
            System.out.println("\n=== QUẢN LÝ SINH VIÊN ===");
            System.out.println("1. Xem danh sách");
            System.out.println("2. Thêm sinh viên");
            System.out.println("3. Sửa thông tin");
            System.out.println("4. Xóa sinh viên");
            System.out.println("5. Thoát");
            System.out.print("Bạn chọn: ");

            int choice = 0;
            try {
                choice = Integer.parseInt(scanner.nextLine()); // Dùng cách này tránh trôi lệnh
            } catch (NumberFormatException e) {
                System.out.println("Vui lòng nhập số!");
                continue;
            }

            switch (choice) {
                case 1:
                    showStudents(conn);
                    break;
                case 2:
                    addStudent(conn, scanner);
                    break;
                case 3:
                    updateStudent(conn, scanner);
                    break;
                case 4:
                    deleteStudent(conn, scanner);
                    break;
                case 5:
                    System.out.println("Tạm biệt!");
                    try { conn.close(); } catch (SQLException e) {}
                    return; // Kết thúc chương trình
                default:
                    System.out.println("Chọn sai, vui lòng chọn lại!");
            }
        }
    }

    // --- 1. Hàm Kết nối Database ---
    public static Connection getConnection() {
        Connection conn = null;
        try {
            // Tùy phiên bản MySQL mà có thể cần Class.forName("com.mysql.cj.jdbc.Driver");
            conn = DriverManager.getConnection(DB_URL, USER, PASS);
            System.out.println("Kết nối Database thành công!");
        } catch (Exception e) {
            System.out.println("Kết nối thất bại!");
            e.printStackTrace();
        }
        return conn;
    }

    // --- 2. Hàm Xem danh sách (Read) ---
    public static void showStudents(Connection conn) {
        try {
            String sql = "SELECT * FROM students";
            Statement stmt = conn.createStatement();
            ResultSet rs = stmt.executeQuery(sql);

            System.out.println("\n--- DANH SÁCH SINH VIÊN ---");
            while (rs.next()) {
                int id = rs.getInt("id");
                String name = rs.getString("full_name");
                String email = rs.getString("email");
                String major = rs.getString("major");
                System.out.printf("ID: %d | Tên: %s | Email: %s | Ngành: %s\n", id, name, email, major);
            }
            System.out.println("---------------------------");
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    // --- 3. Hàm Thêm sinh viên (Create) ---
    public static void addStudent(Connection conn, Scanner scanner) {
        try {
            System.out.println("\n--- THÊM SINH VIÊN MỚI ---");
            System.out.print("Nhập họ tên: ");
            String name = scanner.nextLine();
            System.out.print("Nhập Email: ");
            String email = scanner.nextLine();
            System.out.print("Nhập chuyên ngành: ");
            String major = scanner.nextLine();

            String sql = "INSERT INTO students (full_name, email, major) VALUES (?, ?, ?)";
            PreparedStatement pstmt = conn.prepareStatement(sql);
            pstmt.setString(1, name);
            pstmt.setString(2, email);
            pstmt.setString(3, major);

            int rows = pstmt.executeUpdate();
            if (rows > 0) {
                System.out.println("=> Thêm thành công!");
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    // --- 4. Hàm Sửa sinh viên (Update) ---
    public static void updateStudent(Connection conn, Scanner scanner) {
        try {
            System.out.println("\n--- CẬP NHẬT THÔNG TIN ---");
            System.out.print("Nhập ID sinh viên cần sửa: ");
            int id = Integer.parseInt(scanner.nextLine());

            System.out.print("Nhập tên mới: ");
            String name = scanner.nextLine();
            System.out.print("Nhập email mới: ");
            String email = scanner.nextLine();
            System.out.print("Nhập ngành mới: ");
            String major = scanner.nextLine();

            String sql = "UPDATE students SET full_name = ?, email = ?, major = ? WHERE id = ?";
            PreparedStatement pstmt = conn.prepareStatement(sql);
            pstmt.setString(1, name);
            pstmt.setString(2, email);
            pstmt.setString(3, major);
            pstmt.setInt(4, id);

            int rows = pstmt.executeUpdate();
            if (rows > 0) {
                System.out.println("=> Cập nhật thành công!");
            } else {
                System.out.println("=> Không tìm thấy sinh viên có ID: " + id);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    // --- 5. Hàm Xóa sinh viên (Delete) ---
    public static void deleteStudent(Connection conn, Scanner scanner) {
        try {
            System.out.println("\n--- XÓA SINH VIÊN ---");
            System.out.print("Nhập ID sinh viên cần xóa: ");
            int id = Integer.parseInt(scanner.nextLine());

            String sql = "DELETE FROM students WHERE id = ?";
            PreparedStatement pstmt = conn.prepareStatement(sql);
            pstmt.setInt(1, id);

            int rows = pstmt.executeUpdate();
            if (rows > 0) {
                System.out.println("=> Xóa thành công!");
            } else {
                System.out.println("=> Không tìm thấy sinh viên có ID: " + id);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
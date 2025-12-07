public class Student {
    int id;
    String fullName;
    String email;
    String major;

    public Student() {
    }

    public Student(int id, String fullName, String email, String major) {
        this.id = id;
        this.fullName = fullName;
        this.email = email;
        this.major = major;
    }

    @Override
    public String toString() {
        return "Mã SV: " + id + " | Tên: " + fullName + " | Email: " + email + " | Ngành: " + major;
    }
}
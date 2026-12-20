import java.util.ArrayList;

public class Student extends User {

    private ArrayList<Enrollment> enrollments;

    public Student(int userId, String name, String email, String password) {
        super(userId, name, email, password);
        enrollments = new ArrayList<>();
    }

    public ArrayList<Enrollment> getEnrollments() {
        return enrollments;
    }

    public void addEnrollment(Enrollment enrollment) {
        enrollments.add(enrollment);
    }
}
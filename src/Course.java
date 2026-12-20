public class Course {

    private String courseId;
    private String courseName;
    private int capacity;
    private String period;
    private int enrolledCount;

    public Course(String courseId, String courseName, int capacity, String period) {
        this.courseId = courseId;
        this.courseName = courseName;
        this.capacity = capacity;
        this.period = period;
        this.enrolledCount = 0;
    }

    public String getCourseId() {
        return courseId;
    }

    public String getCourseName() {
        return courseName;
    }

    public int getCapacity() {
        return capacity;
    }

    public String getPeriod() {
        return period;
    }

    public int getEnrolledCount() {
        return enrolledCount;
    }

    public boolean hasAvailableSeat() {
        return enrolledCount < capacity;
    }

    public void increaseEnrollment() {
        enrolledCount++;
    }

    public void updateCourse(String courseName, int capacity, String period) {
        this.courseName = courseName;
        this.capacity = capacity;
        this.period = period;
    }
}
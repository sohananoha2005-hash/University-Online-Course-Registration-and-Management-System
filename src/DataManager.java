import java.io.*;
import java.util.ArrayList;

public class DataManager {

    private static final String USER_FILE = "users_data.txt";
    private static final String COURSE_FILE = "courses_data.txt";




    public static void saveUsers(ArrayList<User> users) {

        try {

            FileWriter writer = new FileWriter(USER_FILE);

            for (User user : users) {

                if (user instanceof Admin) {

                    writer.write("ADMIN|" + user.getUserId() + "|" + user.getName() + "|" + user.getEmail() + "|" + user.getPassword() + "\n");

                } else if (user instanceof Student) {

                    writer.write("STUDENT|" + user.getUserId() + "|" + user.getName() + "|" + user.getEmail() + "|" + user.getPassword() + "\n");
                }
            }

            writer.close();

            System.out.println("User data saved.");

        } catch (IOException e) {

            System.out.println("Error saving user data.");
        }
    }



    public static void loadUsers(ArrayList<User> users) {
        users.clear();


        File file = new File(USER_FILE);

        if (!file.exists()) {
            return;
        }

        try {

            BufferedReader reader = new BufferedReader(new FileReader(file));

            String line;

            while ((line = reader.readLine()) != null) {

                String[] parts = line.split("\\|");

                if (parts.length != 5) {
                    continue;
                }

                String type = parts[0];

                int userId = Integer.parseInt(parts[1]);

                String name = parts[2];
                String email = parts[3];
                String password = parts[4];



                if (type.equals("ADMIN")) {

                    Admin admin = new Admin(userId, name, email, password);

                    users.add(admin);
                }




                else if (type.equals("STUDENT")) {

                    Student student = new Student(userId, name, email, password);

                    users.add(student);
                }
            }

            reader.close();

            System.out.println("User data loaded.");

        } catch (IOException e) {

            System.out.println("Error loading user data.");

        } catch (NumberFormatException e) {

            System.out.println(
                    "Invalid user ID in data file."
            );
        }
    }



    public static void saveCourses(
            ArrayList<Course> courses) {

        try {

            FileWriter writer = new FileWriter(COURSE_FILE);

            for (Course course : courses) {

                writer.write("COURSE|" + course.getCourseId() + "|" + course.getCourseName() + "|" + course.getCapacity() + "|" + course.getPeriod() + "|" + course.getEnrolledCount() + "\n"
                );
            }

            writer.close();

            System.out.println("Course data saved.");

        } catch (IOException e) {

            System.out.println(
                    "Error saving course data."
            );
        }
    }



    public static void loadCourses(
            ArrayList<Course> courses) {
        courses.clear();

        File file = new File(COURSE_FILE);

        if (!file.exists()) {
            return;
        }

        try {

            BufferedReader reader = new BufferedReader(new FileReader(file));

            String line;

            while ((line = reader.readLine()) != null) {

                String[] parts = line.split("\\|");

                if (parts.length != 6) {
                    continue;
                }

                if (parts[0].equals("COURSE")) {

                    String courseId = parts[1];

                    String courseName = parts[2];

                    int capacity = Integer.parseInt(parts[3]);

                    String period = parts[4];



                    Course course = new Course(courseId, courseName, capacity, period);


                    courses.add(course);
                }
            }

            reader.close();

            System.out.println(
                    "Course data loaded."
            );

        } catch (IOException e) {

            System.out.println(
                    "Error loading course data."
            );

        } catch (NumberFormatException e) {

            System.out.println(
                    "Invalid course data in file."
            );
        }
    }
    public static void saveEnrollments(
            ArrayList<Student> students) {

        try {

            FileWriter writer = new FileWriter("enrollments_data.txt");

            for (Student student : students) {

                for (Enrollment enrollment : student.getEnrollments()) {

                    writer.write(student.getUserId() + "|" + enrollment.getCourse().getCourseId() + "\n");
                }
            }

            writer.close();

            System.out.println("Enrollment data saved.");

        } catch (IOException e) {

            System.out.println("Error saving enrollment data.");
        }
    }
    public static void loadEnrollments(
            ArrayList<Student> students,
            ArrayList<Course> courses) {

        File file = new File("enrollments_data.txt");

        if (!file.exists()) {
            return;
        }

        try {

            BufferedReader reader = new BufferedReader(new FileReader(file));

            String line;

            while ((line = reader.readLine()) != null) {

                String[] parts = line.split("\\|");

                if (parts.length != 2) {
                    continue;
                }

                int studentId = Integer.parseInt(parts[0]);

                String courseId = parts[1];

                Student student = null;
                Course course = null;

                for (Student s : students) {

                    if (s.getUserId() == studentId) {
                        student = s;
                        break;
                    }
                }

                for (Course c : courses) {

                    if (c.getCourseId().equals(courseId)) {
                        course = c;
                        break;
                    }
                }

                if (student != null && course != null) {

                    boolean alreadyEnrolled = false;

                    for (Enrollment existing :
                            student.getEnrollments()) {

                        if (existing.getCourse().getCourseId().equals(courseId)) {

                            alreadyEnrolled = true;
                            break;
                        }
                    }

                    if (!alreadyEnrolled) {

                        Enrollment enrollment = new Enrollment(student, course);

                        student.addEnrollment(enrollment);
                        course.increaseEnrollment();
                    }
                }
            }

            reader.close();

            System.out.println("Enrollment data loaded.");

        } catch (IOException e) {

            System.out.println("Error loading enrollment data.");

        } catch (NumberFormatException e) {
            System.out.println("Invalid enrollment data.");
        }
    }
}
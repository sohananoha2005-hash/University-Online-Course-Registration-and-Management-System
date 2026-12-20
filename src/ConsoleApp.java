import java.util.ArrayList;
import java.util.Scanner;

public class ConsoleApp {

    static Scanner input = new Scanner(System.in);

    static ArrayList<User> users = new ArrayList<>();
    static ArrayList<Course> courses = new ArrayList<>();

    static History history = new History();

    public static void main(String[] args) {
        DataManager.loadUsers(users);
        DataManager.loadCourses(courses);

        ArrayList<Student> students = new ArrayList<>();

        for (User user : users) {

            if (user instanceof Student) {
                students.add((Student) user);
            }
        }

        DataManager.loadEnrollments(students, courses);
        history.loadHistory();


        System.out.println(" UNIVERSITY COURSE REGISTRATION SYSTEM");


        while (true) {

            System.out.println("\n1. Register");
            System.out.println("2. Login");
            System.out.println("3. Exit");

            System.out.print("Enter your choice: ");
            int choice = input.nextInt();
            input.nextLine();

            if (choice == 1) {

                registerUser();

            } else if (choice == 2) {

                loginUser();

            } else if (choice == 3) {

                System.out.println("Program closed.");
                break;

            } else {

                System.out.println("Invalid choice.");
            }
        }
    }

    public static void registerUser() {

        System.out.println("\n USER REGISTRATION ");

        System.out.print("Enter User ID: ");
        int userId = input.nextInt();
        input.nextLine();

        // Check duplicate User ID
        for (User user : users) {

            if (user.getUserId() == userId) {

                System.out.println("User already registered!");
                return;
            }
        }

        System.out.print("Enter Name: ");
        String name = input.nextLine();

        System.out.print("Enter Email: ");
        String email = input.nextLine();

        // Check duplicate Email
        for (User user : users) {

            if (user.getEmail().equalsIgnoreCase(email)) {

                System.out.println("Email already registered!");
                return;
            }
        }

        System.out.print("Enter Password: ");
        String password = input.nextLine();

        System.out.println("\nSelect User Type:");
        System.out.println("1. Student");
        System.out.println("2. Admin");

        System.out.print("Enter choice: ");
        int type = input.nextInt();
        input.nextLine();

        if (type == 1) {

            Student student = new Student(userId, name, email, password);

            users.add(student);
            DataManager.saveUsers(users);

            System.out.println("Student registered successfully!");

        } else if (type == 2) {

            Admin admin = new Admin(userId, name, email, password);

            users.add(admin);
            DataManager.saveUsers(users);

            System.out.println("Admin registered successfully!");

        } else {

            System.out.println("Invalid user type.");
        }
    }
    public static void loginUser() {

        System.out.println("\nLOGIN ");

        System.out.print("Enter User ID: ");
        int userId = input.nextInt();
        input.nextLine();

        System.out.print("Enter Password: ");
        String password = input.nextLine();

        for (User user : users) {

            if (user.getUserId() == userId && user.getPassword().equals(password)) {

                System.out.println("\nLogin successful!");
                System.out.println("Welcome, " + user.getName());

                if (user instanceof Admin) {

                    adminMenu((Admin) user);

                } else if (user instanceof Student) {

                    studentMenu((Student) user);
                }

                return;
            }
        }

        System.out.println("Invalid User ID or Password.");
    }

    public static void studentMenu(Student student) {

        while (true) {

            System.out.println("\nSTUDENT MENU ");
            System.out.println("1. View Available Courses");
            System.out.println("2. Enroll in Course");
            System.out.println("3. View My Courses");
            System.out.println("4. Logout");

            System.out.print("Enter your choice: ");
            int choice = input.nextInt();
            input.nextLine();

            if (choice == 1) {

                viewCourses();

            } else if (choice == 2) {

                enrollCourse(student);

            } else if (choice == 3) {

                viewMyCourses(student);

            } else if (choice == 4) {

                System.out.println("Logged out.");
                break;

            } else {

                System.out.println("Invalid choice.");
            }
        }
    }

    public static void adminMenu(Admin admin) {

        while (true) {

            System.out.println("\nADMIN MENU ");
            System.out.println("1. Create Course");
            System.out.println("2. Update Course");
            System.out.println("3. View Courses");
            System.out.println("4. View Enrollment Status");
            System.out.println("5. View History");
            System.out.println("6. Logout");

            System.out.print("Enter your choice: ");
            int choice = input.nextInt();
            input.nextLine();

            if (choice == 1) {

                createCourse(admin);

            } else if (choice == 2) {

                updateCourse(admin);

            } else if (choice == 3) {

                viewCourses();

            } else if (choice == 4) {

                viewEnrollmentStatus();

            } else if (choice == 5) {

                history.showHistory();

            } else if (choice == 6) {

                System.out.println("Logged out.");
                break;

            } else {

                System.out.println("Invalid choice.");
            }
        }
    }

    public static void createCourse(Admin admin) {

        System.out.println("\n CREATE COURSE ");

        System.out.print("Enter Course ID: ");
        String courseId = input.nextLine();

        for (Course course : courses) {

            if (course.getCourseId().equals(courseId)) {

                System.out.println("Course already exists!");
                return;
            }
        }

        System.out.print("Enter Course Name: ");
        String courseName = input.nextLine();

        System.out.print("Enter Capacity: ");
        int capacity = input.nextInt();
        input.nextLine();

        System.out.print("Enter Course Period: ");
        String period = input.nextLine();

        Course course = new Course(courseId, courseName, capacity, period);

        courses.add(course);

        history.addRecord(admin.getName() + " created course " + courseId);

        System.out.println("Course created successfully!");
        FileManager.saveData("COURSE_CREATED: " + courseId + " - " + courseName);
        DataManager.saveCourses(courses);
    }

    public static void updateCourse(Admin admin) {

        System.out.println("\nUPDATE COURSE ");

        System.out.print("Enter Course ID: ");
        String courseId = input.nextLine();

        for (Course course : courses) {

            if (course.getCourseId().equals(courseId)) {

                System.out.print("Enter New Course Name: ");
                String courseName = input.nextLine();

                System.out.print("Enter New Capacity: ");
                int capacity = input.nextInt();
                input.nextLine();

                System.out.print("Enter New Period: ");
                String period = input.nextLine();

                course.updateCourse(courseName, capacity, period
                );

                history.addRecord(admin.getName() + " updated course " + courseId
                );

                System.out.println(
                        "Course updated successfully!"
                );
                DataManager.saveCourses(courses);
                FileManager.saveData(
                        "COURSE_UPDATED: " + courseId +
                                " - " + courseName
                );

                return;
            }
        }

        System.out.println("Course not found.");
    }

    public static void viewCourses() {

        System.out.println("\nAVAILABLE COURSES");

        if (courses.isEmpty()) {

            System.out.println("No courses available.");
            return;
        }

        for (Course course : courses) {

            int available = course.getCapacity() - course.getEnrolledCount();

            System.out.println("\nCourse ID: " + course.getCourseId());

            System.out.println("Course Name: " + course.getCourseName());

            System.out.println("Capacity: " + course.getCapacity());

            System.out.println("Enrolled: " + course.getEnrolledCount());

            System.out.println("Available Seats: " + available);

            System.out.println("Period: " + course.getPeriod());

            System.out.println();
        }
    }

    public static void enrollCourse(Student student) {

        System.out.println("\nCOURSE ENROLLMENT ");

        System.out.print("Enter Course ID: ");
        String courseId = input.nextLine();

        Course selectedCourse = null;

        for (Course course : courses) {

            if (course.getCourseId().equals(courseId)) {

                selectedCourse = course;
                break;
            }
        }

        if (selectedCourse == null) {

            System.out.println("Course not found.");
            return;
        }

        if (!selectedCourse.hasAvailableSeat()) {

            System.out.println("Course is full.");
            return;
        }

        for (Enrollment enrollment :
                student.getEnrollments()) {

            if (enrollment.getCourse()
                    .getCourseId()
                    .equals(courseId)) {

                System.out.println(
                        "You are already enrolled in this course."
                );

                return;
            }
        }

        Enrollment enrollment = new Enrollment(student, selectedCourse);

        student.addEnrollment(enrollment);

        selectedCourse.increaseEnrollment();
        System.out.println("DEBUG - Enrolled count: " + selectedCourse.getEnrolledCount());

        history.addRecord(student.getName() + " enrolled in course " + courseId);

        System.out.println("Enrollment successful!");
        ArrayList<Student> students = new ArrayList<>();

        for (User user : users) {
            if (user instanceof Student) {
                students.add((Student) user);
            }
        }

        DataManager.saveEnrollments(students);
        FileManager.saveData("ENROLLMENT: " + student.getName() + " -> " + courseId);
    }

    public static void viewMyCourses(Student student) {

        System.out.println("\nMY COURSES");

        if (student.getEnrollments().isEmpty()) {

            System.out.println("You are not enrolled in any course.");
            return;
        }

        for (Enrollment enrollment : student.getEnrollments()) {

            Course course = enrollment.getCourse();

            System.out.println("\nCourse ID: " + course.getCourseId());

            System.out.println("Course Name: " + course.getCourseName());

            System.out.println("Capacity: " + course.getCapacity());

            System.out.println("Period: " + course.getPeriod());

            System.out.println();
        }
    }

    public static void viewEnrollmentStatus() {

        System.out.println("\nENROLLMENT STATUS ");

        if (courses.isEmpty()) {

            System.out.println("No courses available.");
            return;
        }

        for (Course course : courses) {

            int enrolled = course.getEnrolledCount();

            int available = course.getCapacity() - enrolled;

            System.out.println("\nCourse ID: " + course.getCourseId());

            System.out.println("Course Name: " + course.getCourseName());

            System.out.println("Capacity: " + course.getCapacity());

            System.out.println("Enrolled: " + enrolled);

            System.out.println("Available Seats: " + available);

            System.out.println();
        }
    }
}
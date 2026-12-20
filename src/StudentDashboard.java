import javax.swing.*;
import java.awt.*;
import java.util.ArrayList;

public class StudentDashboard extends JFrame {

    private Student student;

    public StudentDashboard(Student student) {

        this.student = student;

        setTitle("Student Dashboard");
        setSize(500, 450);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        JPanel panel = new JPanel(new GridBagLayout());

        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(8, 10, 8, 10);
        gbc.fill = GridBagConstraints.HORIZONTAL;

        JLabel titleLabel = new JLabel("STUDENT DASHBOARD");

        titleLabel.setFont(new Font("Arial", Font.BOLD, 20)
        );

        gbc.gridx = 0;
        gbc.gridy = 0;
        gbc.anchor = GridBagConstraints.CENTER;

        panel.add(titleLabel, gbc);


        JLabel welcomeLabel = new JLabel(
                        "Welcome, " + student.getName()
                );

        gbc.gridy = 1;

        panel.add(welcomeLabel, gbc);


        JButton availableButton = new JButton("View Available Courses");

        gbc.gridy = 2;

        panel.add(availableButton, gbc);

        availableButton.addActionListener(
                e -> viewAvailableCourses()
        );


        JButton enrollButton = new JButton("Enroll in Course");

        gbc.gridy = 3;

        panel.add(enrollButton, gbc);

        enrollButton.addActionListener(
                e -> enrollCourse()
        );


        JButton myCoursesButton = new JButton("View My Courses");

        gbc.gridy = 4;

        panel.add(myCoursesButton, gbc);

        myCoursesButton.addActionListener(
                e -> viewMyCourses()
        );


        JButton logoutButton = new JButton("Logout");

        gbc.gridy = 5;

        panel.add(logoutButton, gbc);

        logoutButton.addActionListener(
                e -> logout()
        );


        add(panel);
    }


    private void viewAvailableCourses() {

        StringBuilder coursesText = new StringBuilder();


        if (ConsoleApp.courses.isEmpty()) {

            coursesText.append(
                    "No courses available."
            );

        } else {

            boolean found = false;

            for (Course course : ConsoleApp.courses) {

                int available = course.getCapacity() - course.getEnrolledCount();


                if (available > 0) {

                    found = true;

                    coursesText.append("Course ID: " + course.getCourseId() + "\n"
                    );

                    coursesText.append("Course Name: " + course.getCourseName() + "\n"
                    );

                    coursesText.append("Capacity: " + course.getCapacity() + "\n"
                    );

                    coursesText.append("Available Seats: " + available + "\n"
                    );

                    coursesText.append("Period: " + course.getPeriod() + "\n"
                    );

                    coursesText.append("\n\n");
                }
            }

            if (!found) {

                coursesText.append(
                        "No courses with available seats."
                );
            }
        }


        JTextArea textArea = new JTextArea(coursesText.toString()
                );

        textArea.setEditable(false);


        JScrollPane scrollPane = new JScrollPane(textArea);

        scrollPane.setPreferredSize(new Dimension(400, 300)
        );


        JOptionPane.showMessageDialog(
                this,
                scrollPane,
                "Available Courses",
                JOptionPane.INFORMATION_MESSAGE
        );
    }


    private void enrollCourse() {

        String courseId = JOptionPane.showInputDialog(
                        this,
                        "Enter Course ID:"
                );


        if (courseId == null) {
            return;
        }


        courseId = courseId.trim();


        if (courseId.isEmpty()) {

            JOptionPane.showMessageDialog(
                    this,
                    "Course ID is required."
            );

            return;
        }


        Course selectedCourse = null;


        for (Course course :
                ConsoleApp.courses) {

            if (course.getCourseId()
                    .equalsIgnoreCase(courseId)) {

                selectedCourse = course;
                break;
            }
        }


        if (selectedCourse == null) {

            JOptionPane.showMessageDialog(
                    this,
                    "Course not found."
            );

            return;
        }


        if (!selectedCourse.hasAvailableSeat()) {

            JOptionPane.showMessageDialog(
                    this,
                    "Course is full."
            );

            return;
        }


        for (Enrollment enrollment : student.getEnrollments()) {

            if (enrollment.getCourse()
                    .getCourseId()
                    .equalsIgnoreCase(courseId)) {

                JOptionPane.showMessageDialog(
                        this,
                        "You are already enrolled in this course."
                );

                return;
            }
        }


        Enrollment enrollment = new Enrollment(
                        student,
                        selectedCourse
                );


        student.addEnrollment(
                enrollment
        );


        selectedCourse.increaseEnrollment();


        ConsoleApp.history.addRecord(
                student.getName()
                        + " enrolled in course "
                        + courseId
        );


        ArrayList<Student> students = new ArrayList<>();


        for (User user : ConsoleApp.users) {

            if (user instanceof Student) {

                students.add((Student) user);
            }
        }


        DataManager.saveEnrollments(
                students
        );


        DataManager.saveCourses(
                ConsoleApp.courses
        );


        FileManager.saveData("ENROLLMENT: " + student.getName() + " -> " + courseId
        );


        JOptionPane.showMessageDialog(
                this,
                "Enrollment successful!"
        );
    }


    private void viewMyCourses() {

        StringBuilder coursesText = new StringBuilder();


        if (student.getEnrollments().isEmpty()) {

            coursesText.append(
                    "You are not enrolled in any course."
            );

        } else {

            for (Enrollment enrollment : student.getEnrollments()) {

                Course course = enrollment.getCourse();


                coursesText.append("Course ID: " + course.getCourseId() + "\n"
                );


                coursesText.append("Course Name: " + course.getCourseName() + "\n"
                );


                coursesText.append("Period: " + course.getPeriod() + "\n"
                );


                coursesText.append("\n\n");
            }
        }


        JTextArea textArea = new JTextArea(
                        coursesText.toString()
                );

        textArea.setEditable(false);


        JScrollPane scrollPane = new JScrollPane(textArea);


        scrollPane.setPreferredSize(new Dimension(400, 300)
        );


        JOptionPane.showMessageDialog(
                this,
                scrollPane,
                "My Courses",
                JOptionPane.INFORMATION_MESSAGE
        );
    }


    private void logout() {

        int choice = JOptionPane.showConfirmDialog(
                        this,
                        "Are you sure you want to logout?",
                        "Logout",
                        JOptionPane.YES_NO_OPTION
                );


        if (choice == JOptionPane.YES_OPTION) {

            dispose();

            LoginFrame frame = new LoginFrame();

            frame.setVisible(true);
        }
    }
}
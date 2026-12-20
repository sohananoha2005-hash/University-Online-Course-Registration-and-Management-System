import javax.swing.*;
import java.awt.*;

public class AdminDashboard extends JFrame {

    private Admin admin;

    public AdminDashboard(Admin admin) {

        this.admin = admin;

        setTitle("Admin Dashboard");
        setSize(500, 500);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        JPanel panel = new JPanel(new GridBagLayout());

        GridBagConstraints gbc = new GridBagConstraints();

        gbc.insets = new Insets(8, 10, 8, 10);
        gbc.fill = GridBagConstraints.HORIZONTAL;

        JLabel titleLabel = new JLabel("ADMIN DASHBOARD");

        titleLabel.setFont(new Font("Arial", Font.BOLD, 20)
        );

        gbc.gridx = 0;
        gbc.gridy = 0;
        gbc.gridwidth = 1;
        gbc.anchor = GridBagConstraints.CENTER;

        panel.add(titleLabel, gbc);


        JLabel welcomeLabel = new JLabel(
                        "Welcome, " + admin.getName()
                );

        gbc.gridy = 1;

        panel.add(welcomeLabel, gbc);


        JButton createButton = new JButton("Create Course");

        gbc.gridy = 2;

        panel.add(createButton, gbc);

        createButton.addActionListener(e -> createCourse()
        );


        JButton updateButton = new JButton("Update Course");

        gbc.gridy = 3;

        panel.add(updateButton, gbc);

        updateButton.addActionListener(e -> updateCourse()
        );


        JButton viewButton = new JButton("View Courses");

        gbc.gridy = 4;

        panel.add(viewButton, gbc);

        viewButton.addActionListener(e -> viewCourses()
        );


        JButton enrollmentButton = new JButton("Enrollment Status");

        gbc.gridy = 5;

        panel.add(enrollmentButton, gbc);

        enrollmentButton.addActionListener(e -> viewEnrollmentStatus()
        );


        JButton historyButton = new JButton("View History");

        gbc.gridy = 6;

        panel.add(historyButton, gbc);

        historyButton.addActionListener(e -> viewHistory()
        );


        JButton logoutButton = new JButton("Logout");

        gbc.gridy = 7;

        panel.add(logoutButton, gbc);

        logoutButton.addActionListener(e -> logout()
        );


        add(panel);
    }


    private void viewCourses() {

        StringBuilder coursesText = new StringBuilder();

        if (ConsoleApp.courses.isEmpty()) {

            coursesText.append(
                    "No courses available."
            );

        } else {

            for (Course course : ConsoleApp.courses) {

                int available = course.getCapacity() - course.getEnrolledCount();

                coursesText.append("Course ID: " + course.getCourseId() + "\n"
                );

                coursesText.append("Course Name: " + course.getCourseName() + "\n"
                );

                coursesText.append("Capacity: " + course.getCapacity() + "\n"
                );

                coursesText.append("Enrolled: " + course.getEnrolledCount() + "\n"
                );

                coursesText.append("Available Seats: " + available + "\n"
                );

                coursesText.append("Period: " + course.getPeriod() + "\n"
                );

                coursesText.append("\n\n"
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


    private void createCourse() {

        JTextField courseIdField = new JTextField(15);

        JTextField courseNameField = new JTextField(15);

        JTextField capacityField = new JTextField(15);

        JTextField periodField = new JTextField(15);

        JPanel panel = new JPanel(new GridLayout(
                                4, 2, 5, 5)
                );

        panel.add(new JLabel("Course ID:")
        );

        panel.add(courseIdField);

        panel.add(new JLabel("Course Name:")
        );

        panel.add(courseNameField);

        panel.add(new JLabel("Capacity:")
        );

        panel.add(capacityField);

        panel.add(new JLabel("Period:")
        );

        panel.add(periodField);


        int result = JOptionPane.showConfirmDialog(
                        this,
                        panel,
                        "Create Course",
                        JOptionPane.OK_CANCEL_OPTION
                );


        if (result == JOptionPane.OK_OPTION) {

            try {

                String courseId = courseIdField.getText().trim();

                String courseName = courseNameField.getText().trim();

                int capacity = Integer.parseInt(capacityField.getText().trim()
                        );

                String period = periodField.getText().trim();


                if (courseId.isEmpty() || courseName.isEmpty() || period.isEmpty()) {

                    JOptionPane.showMessageDialog(
                            this,
                            "All fields are required."
                    );

                    return;
                }


                for (Course course : ConsoleApp.courses) {

                    if (course.getCourseId().equalsIgnoreCase(courseId
                            )) {

                        JOptionPane.showMessageDialog(
                                this,
                                "Course ID already exists."
                        );

                        return;
                    }
                }


                if (capacity <= 0) {

                    JOptionPane.showMessageDialog(
                            this,
                            "Capacity must be greater than 0."
                    );

                    return;
                }


                Course course = new Course(courseId, courseName, capacity, period
                        );


                ConsoleApp.courses.add(course);

                DataManager.saveCourses(ConsoleApp.courses
                );


                ConsoleApp.history.addRecord(ConsoleApp.users.get(0).getName() + " created course " + courseId
                );


                FileManager.saveData("COURSE_CREATED: " + courseId
                );


                JOptionPane.showMessageDialog(
                        this,
                        "Course created successfully!"
                );


            } catch (NumberFormatException e) {

                JOptionPane.showMessageDialog(
                        this,
                        "Capacity must be a number."
                );
            }
        }
    }


    private void updateCourse() {

        JTextField courseIdField = new JTextField(15);

        JTextField courseNameField = new JTextField(15);

        JTextField capacityField = new JTextField(15);

        JTextField periodField =
                new JTextField(15);

        JPanel panel = new JPanel(new GridLayout(
                                4, 2, 5, 5
                        )
                );


        panel.add(new JLabel("Course ID:")
        );

        panel.add(courseIdField);

        panel.add(new JLabel("New Course Name:")
        );

        panel.add(courseNameField);

        panel.add(new JLabel("New Capacity:")
        );

        panel.add(capacityField);

        panel.add(new JLabel("New Period:")
        );

        panel.add(periodField);


        int result = JOptionPane.showConfirmDialog(
                        this,
                        panel,
                        "Update Course",
                        JOptionPane.OK_CANCEL_OPTION
                );


        if (result !=
                JOptionPane.OK_OPTION) {

            return;
        }


        String courseId = courseIdField.getText().trim();

        String courseName = courseNameField.getText().trim();

        String period = periodField.getText().trim();


        if (courseId.isEmpty() || courseName.isEmpty() || period.isEmpty()) {

            JOptionPane.showMessageDialog(
                    this,
                    "All fields are required."
            );

            return;
        }


        try {

            int capacity = Integer.parseInt(capacityField.getText().trim()
                    );


            if (capacity <= 0) {

                JOptionPane.showMessageDialog(
                        this,
                        "Capacity must be greater than 0."
                );

                return;
            }


            for (Course course : ConsoleApp.courses) {

                if (course.getCourseId().equalsIgnoreCase(courseId
                        )) {

                    course.updateCourse(courseName, capacity, period
                    );


                    DataManager.saveCourses(ConsoleApp.courses
                    );


                    ConsoleApp.history.addRecord("Admin updated course " + courseId
                    );


                    FileManager.saveData("COURSE_UPDATED: " + courseId
                    );


                    JOptionPane.showMessageDialog(
                            this,
                            "Course updated successfully!"
                    );

                    return;
                }
            }


            JOptionPane.showMessageDialog(
                    this,
                    "Course not found."
            );


        } catch (NumberFormatException e) {

            JOptionPane.showMessageDialog(
                    this,
                    "Capacity must be a number."
            );
        }
    }


    private void viewEnrollmentStatus() {

        StringBuilder status = new StringBuilder();


        if (ConsoleApp.courses.isEmpty()) {

            status.append("No courses available."
            );

        } else {

            for (Course course : ConsoleApp.courses) {

                int enrolled = course.getEnrolledCount();

                int available = course.getCapacity() - enrolled;


                status.append(
                        "Course ID: "
                                + course.getCourseId()
                                + "\n"
                );

                status.append(
                        "Course Name: "
                                + course.getCourseName()
                                + "\n"
                );

                status.append(
                        "Capacity: "
                                + course.getCapacity()
                                + "\n"
                );

                status.append(
                        "Enrolled: "
                                + enrolled
                                + "\n"
                );

                status.append(
                        "Available Seats: "
                                + available
                                + "\n"
                );


                status.append(
                        "Enrolled Students:\n"
                );


                boolean found = false;


                for (User user : ConsoleApp.users) {

                    if (user instanceof Student) {

                        Student student = (Student) user;


                        for (Enrollment enrollment :
                                student.getEnrollments()) {

                            if (enrollment.getCourse().getCourseId().equalsIgnoreCase(course.getCourseId()
                                    )) {


                                status.append(
                                        "Student ID: "
                                                + student
                                                .getUserId()
                                                + "\n"
                                );


                                status.append(
                                        "Student Name: "
                                                + student
                                                .getName()
                                                + "\n"
                                );


                                found = true;
                            }
                        }
                    }
                }


                if (!found) {

                    status.append(
                            "No students enrolled.\n"
                    );
                }


                status.append(
                        "\n\n\n"
                );
            }
        }


        JTextArea textArea = new JTextArea(
                        status.toString()
                );

        textArea.setEditable(false);


        JScrollPane scrollPane = new JScrollPane(textArea);


        scrollPane.setPreferredSize(new Dimension(450, 350)
        );


        JOptionPane.showMessageDialog(
                this,
                scrollPane,
                "Enrollment Status",
                JOptionPane.INFORMATION_MESSAGE
        );
    }


    private void viewHistory() {

        if (ConsoleApp.history
                .getRecords()
                .isEmpty()) {

            JOptionPane.showMessageDialog(
                    this,
                    "No history available."
            );

            return;
        }


        StringBuilder historyText = new StringBuilder();


        for (String record : ConsoleApp.history.getRecords()) {

            historyText.append("- ")
                    .append(record)
                    .append("\n");
        }


        JTextArea textArea = new JTextArea(historyText.toString()
                );

        textArea.setEditable(false);


        JScrollPane scrollPane = new JScrollPane(textArea);


        scrollPane.setPreferredSize(new Dimension(400, 300)
        );


        JOptionPane.showMessageDialog(
                this,
                scrollPane,
                "System History",
                JOptionPane.INFORMATION_MESSAGE
        );
    }


    private void logout() {

        int choice =
                JOptionPane.showConfirmDialog(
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
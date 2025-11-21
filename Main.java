package StudentManagementSystem;

import java.sql.Date;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.List;
import java.util.Scanner;

public class Main {
    private static final Scanner sc = new Scanner(System.in);
    private static final StudentDAO dao = new StudentDAO();

    public static void main(String[] args) {
        // Load MySQL JDBC Driver
        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
        } catch (ClassNotFoundException e) {
            System.out.println("MySQL JDBC Driver not found! ❌");
            return;
        }

        while (true) {
            System.out.println("\n<----- STUDENT MANAGEMENT SYSTEM ----->");
            System.out.println("1. ADD STUDENT");
            System.out.println("2. VIEW ALL STUDENTS");
            System.out.println("3. UPDATE STUDENT");
            System.out.println("4. DELETE STUDENT");
            System.out.println("5. EXIT ❌");
            System.out.print("ENTER YOUR CHOICE: ");
            int choice = sc.nextInt();
            sc.nextLine();  // Consume newline

            switch (choice) {
                case 1:
                    addStudent();
                    break;
                case 2:
                    viewStudents();
                    break;
                case 3:
                    updateStudent();
                    break;
                case 4:
                    deleteStudent();
                    break;
                case 5:
                    System.out.println("THANK YOU FOR USING STUDENT MANAGEMENT SYSTEM 😊");
                    return;
                default:
                    System.out.println("INVALID CHOICE! ❌");
            }
        }
    }

    private static void addStudent() {
        System.out.println("\n--- ADD STUDENT ---");
        System.out.print("Enter Name: ");
        String name = sc.nextLine().trim();
        System.out.print("Enter Roll No: ");
        String rollNo = sc.nextLine().trim();
        System.out.print("Enter Father Name: ");
        String fatherName = sc.nextLine().trim();
        System.out.print("Enter Gender (Male/Female/Other): ");
        String gender = sc.nextLine().trim();
        System.out.print("Enter City: ");
        String city = sc.nextLine().trim();
        System.out.print("Enter Date of Birth (YYYY-MM-DD): ");
        String dobStr = sc.nextLine().trim();

        // Validation
        if (name.isEmpty() || rollNo.isEmpty() || fatherName.isEmpty() || city.isEmpty() || dobStr.isEmpty()) {
            System.out.println("All fields are required! ❌");
            return;
        }
        if (!gender.equalsIgnoreCase("Male") && !gender.equalsIgnoreCase("Female") && !gender.equalsIgnoreCase("Other")) {
            System.out.println("Invalid gender! ❌");
            return;
        }
        if (dao.rollNoExists(rollNo)) {
            System.out.println("Roll No already exists! ❌");
            return;
        }

        try {
            Date dob = Date.valueOf(dobStr);
            Student student = new Student(name, rollNo, fatherName, gender, city, dob);
            if (dao.addStudent(student)) {
                System.out.println("STUDENT ADDED SUCCESSFULLY ✅");
            } else {
                System.out.println("FAILED TO ADD STUDENT ❌");
            }
        } catch (IllegalArgumentException e) {
            System.out.println("Invalid date format! Use YYYY-MM-DD. ❌");
        }
    }

    private static void viewStudents() {
        System.out.println("\n--- ALL STUDENTS ---");
        List<Student> students = dao.getAllStudents();
        if (students.isEmpty()) {
            System.out.println("No students found.");
            return;
        }
        System.out.println("+----+--------------------+----------+----------------------+--------+----------+------------+");
        System.out.println("| ID | Name               | Roll No  | Father Name          | Gender | City     | DOB        |");
        System.out.println("+----+--------------------+----------+----------------------+--------+----------+------------+");
        for (Student s : students) {
            System.out.printf("| %-2d | %-18s | %-8s | %-20s | %-6s | %-8s | %-10s |\n",
                    s.getId(), s.getName(), s.getRollNo(), s.getFatherName(), s.getGender(), s.getCity(), s.getDob());
        }
        System.out.println("+----+--------------------+----------+----------------------+--------+----------+------------+");
    }

    private static void updateStudent() {
        System.out.println("\n--- UPDATE STUDENT ---");
        System.out.print("Enter Roll No to update: ");
        String rollNo = sc.nextLine().trim();
        if (!dao.rollNoExists(rollNo)) {
            System.out.println("Student with Roll No not found! ❌");
            return;
        }

        // Prompt for new details (reuse add logic)
        System.out.print("Enter New Name: ");
        String name = sc.nextLine().trim();
        System.out.print("Enter New Father Name: ");
        String fatherName = sc.nextLine().trim();
        System.out.print("Enter New Gender (Male/Female/Other): ");
        String gender = sc.nextLine().trim();
        System.out.print("Enter New City: ");
        String city = sc.nextLine().trim();
        System.out.print("Enter New Date of Birth (YYYY-MM-DD): ");
        String dobStr = sc.nextLine().trim();

        if (name.isEmpty() || fatherName.isEmpty() || city.isEmpty() || dobStr.isEmpty()) {
            System.out.println("All fields are required! ❌");
            return;
        }
        if (!gender.equalsIgnoreCase("Male") && !gender.equalsIgnoreCase("Female") && !gender.equalsIgnoreCase("Other")) {
            System.out.println("Invalid Gender! ❌");
            return;
        }

        try {
            Date dob = Date.valueOf(dobStr);
            Student updatedStudent = new Student(name, rollNo, fatherName, gender, city, dob);
            if (dao.updateStudent(rollNo, updatedStudent)) {
                System.out.println("STUDENT UPDATED SUCCESSFULLY ✅");
            } else {
                System.out.println("FAILED TO UPDATE STUDENT ❌");
            }
        } catch (IllegalArgumentException e) {
            System.out.println("Invalid date format! Use YYYY-MM-DD. ❌");
        }
    }

    private static void deleteStudent() {
        System.out.println("\n--- DELETE STUDENT ---");
        System.out.print("Enter Roll No to delete: ");
        String rollNo = sc.nextLine().trim();
        if (!dao.rollNoExists(rollNo)) {
            System.out.println("Student with Roll No not found! ❌");
            return;
        }
        System.out.print("Are you sure? (yes/no): ");
        String confirm = sc.nextLine().trim();
        if (confirm.equalsIgnoreCase("yes")) {
            if (dao.deleteStudent(rollNo)) {
                System.out.println("STUDENT DELETED SUCCESSFULLY ✅");
            } else {
                System.out.println("FAILED TO DELETE STUDENT ❌");
            }
        } else {
            System.out.println("Deletion cancelled.");
        }
    }
}
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

class Student {
    private String name;
    private int rollNumber;
    private String grade;
    private String email;

    public Student(String name, int rollNumber, String grade, String email) {
        this.name = name;
        this.rollNumber = rollNumber;
        this.grade = grade;
        this.email = email;
    }

    public int getRollNumber() {
        return rollNumber;
    }

    public void update(String name, String grade, String email) {
        this.name = name;
        this.grade = grade;
        this.email = email;
    }

    @Override
    public String toString() {
        return "Roll: " + rollNumber + ", Name: " + name + ", Grade: " + grade + ", Email: " + email;
    }
}

class StudentManagementSystemCore {
    private List<Student> students = new ArrayList<>();

    public void addStudent(Student s) {
        students.add(s);
        System.out.println("Student added.");
    }

    public void removeStudent(int roll) {
        Student found = findByRoll(roll);
        if (found != null) {
            students.remove(found);
            System.out.println("Student removed.");
        } else {
            System.out.println("No student found with that roll number.");
        }
    }

    public void updateStudent(int roll, String name, String grade, String email) {
        Student found = findByRoll(roll);
        if (found != null) {
            found.update(name, grade, email);
            System.out.println("Student updated.");
        } else {
            System.out.println("No student found with that roll number.");
        }
    }

    public void displayAll() {
        if (students.isEmpty()) {
            System.out.println("No students in the system.");
            return;
        }
        for (Student s : students) {
            System.out.println(s);
        }
    }

    public void searchStudent(int roll) {
        Student found = findByRoll(roll);
        if (found != null) {
            System.out.println(found);
        } else {
            System.out.println("No student found with that roll number.");
        }
    }

    private Student findByRoll(int roll) {
        for (Student s : students) {
            if (s.getRollNumber() == roll) {
                return s;
            }
        }
        return null;
    }
}

public class StudentManagementSystemApp {

    public static void main(String[] args) {
        StudentManagementSystemCore sms = new StudentManagementSystemCore();
        Scanner scanner = new Scanner(System.in);
        int choice;

        do {
            showMenu();
            while (!scanner.hasNextInt()) {
                System.out.print("Enter a valid option number: ");
                scanner.next();
            }
            choice = scanner.nextInt();

            switch (choice) {
                case 1 -> addStudentFlow(scanner, sms);
                case 2 -> editStudentFlow(scanner, sms);
                case 3 -> removeStudentFlow(scanner, sms);
                case 4 -> searchStudentFlow(scanner, sms);
                case 5 -> sms.displayAll();
                case 6 -> System.out.println("Exiting Student Management System.");
                default -> System.out.println("Invalid option.");
            }

        } while (choice != 6);

        scanner.close();
    }

    private static void showMenu() {
        System.out.println("=== STUDENT MANAGEMENT SYSTEM ===");
        System.out.println("1. Add Student");
        System.out.println("2. Edit Student");
        System.out.println("3. Remove Student");
        System.out.println("4. Search Student");
        System.out.println("5. Display All Students");
        System.out.println("6. Exit");
        System.out.print("Choose an option: ");
    }

    private static void addStudentFlow(Scanner scanner, StudentManagementSystemCore sms) {
        System.out.print("Enter roll number: ");
        int roll = readInt(scanner);
        scanner.nextLine(); // clear newline
        System.out.print("Enter name: ");
        String name = scanner.nextLine().trim();
        System.out.print("Enter grade: ");
        String grade = scanner.nextLine().trim();
        System.out.print("Enter email: ");
        String email = scanner.nextLine().trim();

        if (name.isEmpty() || grade.isEmpty() || email.isEmpty()) {
            System.out.println("All fields are mandatory.");
            return;
        }

        sms.addStudent(new Student(name, roll, grade, email));
    }

    private static void editStudentFlow(Scanner scanner, StudentManagementSystemCore sms) {
        System.out.print("Enter roll number of student to edit: ");
        int roll = readInt(scanner);
        scanner.nextLine();
        System.out.print("Enter new name: ");
        String name = scanner.nextLine().trim();
        System.out.print("Enter new grade: ");
        String grade = scanner.nextLine().trim();
        System.out.print("Enter new email: ");
        String email = scanner.nextLine().trim();

        if (name.isEmpty() || grade.isEmpty() || email.isEmpty()) {
            System.out.println("All fields are mandatory.");
            return;
        }

        sms.updateStudent(roll, name, grade, email);
    }

    private static void removeStudentFlow(Scanner scanner, StudentManagementSystemCore sms) {
        System.out.print("Enter roll number of student to remove: ");
        int roll = readInt(scanner);
        sms.removeStudent(roll);
    }

    private static void searchStudentFlow(Scanner scanner, StudentManagementSystemCore sms) {
        System.out.print("Enter roll number of student to search: ");
        int roll = readInt(scanner);
        sms.searchStudent(roll);
    }

    private static int readInt(Scanner scanner) {
        while (!scanner.hasNextInt()) {
            System.out.print("Enter a valid integer: ");
            scanner.next();
        }
        return scanner.nextInt();
    }
}
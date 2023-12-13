package JAVAEEText1;

import java.util.List;
import java.util.Scanner;

public class StudentUI {
    private StudentManager manager;
    private Scanner scanner;

    public StudentUI() {
        manager = new StudentManager();
        scanner = new Scanner(System.in);
    }

    public void addStudent() {
        System.out.print("Enter student ID: ");
        int id = scanner.nextInt();
        scanner.nextLine(); // consume newline character
        System.out.print("Enter student name: ");
        String name = scanner.nextLine();
        System.out.print("Enter student age: ");
        int age = scanner.nextInt();
        scanner.nextLine(); // consume newline character
        Student student = new Student(id, name, age);
        manager.addStudent(student);
    }

    public void updateStudent() {
        System.out.print("Enter student ID to update: ");
        int id = scanner.nextInt();
        scanner.nextLine(); // consume newline character
        System.out.print("Enter updated student name: ");
        String name = scanner.nextLine();
        System.out.print("Enter updated student age: ");
        int age = scanner.nextInt();
        scanner.nextLine(); // consume newline character
        Student student = new Student(id, name, age);
        manager.updateStudent(id, student);
    }

    public void deleteStudent() {
        System.out.print("Enter student ID to delete: ");
        int id = scanner.nextInt();
        manager.deleteStudent(id);
    }

    public void displayStudents() {
        List<Student> students = manager.getAllStudents();
        if (students.isEmpty()) {
            System.out.println("No students in the database");
        } else {
            System.out.println("ID\tName\tAge");
            for (Student student : students) {
                System.out.println(student.getID() + "\t" + student.getName() + "\t" + student.getAge());
            }
        }
    }
}

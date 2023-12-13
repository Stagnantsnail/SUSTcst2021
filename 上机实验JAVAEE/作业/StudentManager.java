package JAVAEEText1;

import java.util.List;

public class StudentManager {
    private StudentDatabase database;

    public StudentManager() {
        database = new StudentDatabase();
    }

    public void addStudent(Student student) {
        database.addStudent(student);
    }

    public void updateStudent(int id, Student student) {
        database.updateStudent(id, student);
    }

    public void deleteStudent(int id) {
        database.deleteStudent(id);
    }

    public List<Student> getAllStudents() {
        return database.getAllStudents();
    }

    public Student getStudentById(int id) {
        return database.getStudentById(id);
    }
}

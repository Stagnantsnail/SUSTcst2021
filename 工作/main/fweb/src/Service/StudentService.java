package Service;

import Pojo.Student;

import java.util.ArrayList;

public interface StudentService {

     ArrayList<Student> selectAll();

     int add(Student student);

     Student selectByName(String name);
}

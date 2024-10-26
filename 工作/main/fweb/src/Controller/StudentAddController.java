package Controller;

import Pojo.Student;
import Service.Impl.StudentServiceImpl;
import Service.StudentService;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;

@WebServlet("/addStudent")
public class StudentAddController extends HttpServlet {

    private StudentService studentService=new StudentServiceImpl();

    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        Student student =new Student();
        student.setName(request.getParameter("username"));
        student.setName(request.getParameter("password"));
        int rows=studentService.add(student);
        if(rows==0){


            request.getRequestDispatcher("display.jsp").forward(request,response);
        }
    }


}
package Controller;

import Service.Impl.StudentServiceImpl;
import Service.StudentService;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;

@WebServlet("/loginManagement")
public class StudentLoginController extends HttpServlet {

    private StudentService studentService=new StudentServiceImpl();

    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        StudentService studentService=new StudentServiceImpl();

        String username=request.getParameter("username");

        studentService.selectByName(username);


    }

}

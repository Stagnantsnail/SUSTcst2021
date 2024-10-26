package Controller;

import Pojo.Student;
import Service.Impl.StudentServiceImpl;
import Service.StudentService;
import util.JDBCutils;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.sql.ResultSet;

@WebServlet("/ajaxServlet")
public class ajaxServlet extends HttpServlet {
    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {

    }

    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        System.out.println(request.getParameter("name"));
        String name=request.getParameter("name");
        StudentService studentService=new StudentServiceImpl();
        Student s=studentService.selectByName(name);
        String strjson=s.toJson();
        response.getWriter().print(strjson);
    }
}

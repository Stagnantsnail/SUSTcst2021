//import dao.StudentScoreDao;
//import dao.impl.StudentScoreDaoImpl;
//import dto.StudentScoreDto;
//import javax.servlet.ServletException;
//import javax.servlet.annotation.WebServlet;
//import javax.servlet.http.HttpServlet;
//import javax.servlet.http.HttpServletRequest;
//import javax.servlet.http.HttpServletResponse;
//import java.io.IOException;
//import java.util.List;
//
//@WebServlet("/studentListServlet")
//public class StudentListServlet extends HttpServlet {
//    private StudentScoreDao studentScoreDao = new StudentScoreDaoImpl();
//
//    @Override
//    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
//        List<StudentScoreDto> studentList = new ArrayList<>();
//        List<StudentScoreDto> classList = new ArrayList<>();
//
//        try {
//            studentList = studentScoreDao.getStudentList();
//            classList = studentScoreDao.getClassList();
//        } catch (Exception e) {
//            e.printStackTrace();
//            request.setAttribute("error", "查询数据时发生错误");
//        }
//
//        request.setAttribute("list", studentList);
//        request.setAttribute("classList", classList);
//        request.getRequestDispatcher("studentList.jsp").forward(request, response);
//    }
//}
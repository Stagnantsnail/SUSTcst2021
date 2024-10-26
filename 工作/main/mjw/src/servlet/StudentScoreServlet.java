package servlet;

import dao.StudentScoreDAO;
import dto.StudentScore;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.util.List;

@WebServlet("/studentScores")
public class StudentScoreServlet extends HttpServlet {
    private StudentScoreDAO studentScoreDAO = new StudentScoreDAO();

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        List<StudentScore> scores = studentScoreDAO.getAllStudentScores();
        request.setAttribute("scores", scores);
        request.getRequestDispatcher("/WEB-INF/jsp/studentScores.jsp").forward(request, response);
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        int id = Integer.parseInt(request.getParameter("id"));
        if (studentScoreDAO.deleteScoreById(id)) {
            response.sendRedirect(request.getContextPath() + "/studentScores");
        } else {
            response.sendError(HttpServletResponse.SC_INTERNAL_SERVER_ERROR, "删除失败");
        }
    }
}
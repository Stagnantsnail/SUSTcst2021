package servlet;

import util.JDBCutils;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.sql.Connection;
import java.sql.Date;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import java.util.Calendar;

@WebServlet("/RegisterServlet")
public class RegisterServlet extends HttpServlet {
    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        String scenarioGroup = request.getParameter("scenario_group");
        String scenarioNo = request.getParameter("scenario_no");
        String scenarioIllustrate = request.getParameter("scenario_illustrate");

        try (Connection conn = JDBCutils.getConnection()) {
            String sql = "UPDATE TB_SCENARIO SET SCENARIO_ILLUSTRATE = ?, UPDATE_DATE = ? WHERE SCENARIO_GROUP = ?";
            PreparedStatement pstmt = conn.prepareStatement(sql);
            pstmt.setString(1, scenarioIllustrate);
            pstmt.setDate(2, new Date(Calendar.getInstance().getTimeInMillis()));
            pstmt.setString(3, scenarioGroup);
            int rowsAffected = pstmt.executeUpdate();

            if (rowsAffected > 0) {
                response.getWriter().println("<script>alert('更新しました');</script>");
            } else {
                response.getWriter().println("<script>alert('該当するシナリオが見つかりません');</script>");
            }
        } catch (SQLException e) {
            e.printStackTrace();
            response.getWriter().println("<script>alert('データベースエラー');</script>");
        } finally {
            request.getRequestDispatcher("index.jsp").include(request, response);
        }
    }
}
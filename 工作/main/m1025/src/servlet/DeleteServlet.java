package servlet;

import util.JDBCutils;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;

@WebServlet("/DeleteServlet")
public class DeleteServlet extends HttpServlet {
    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        String scenarioGroup = request.getParameter("scenario_group");
        try (Connection conn = JDBCutils.getConnection()) {
            String sql = "DELETE FROM TB_SCENARIO WHERE SCENARIO_GROUP = ?";
            PreparedStatement pstmt = conn.prepareStatement(sql);
            pstmt.setString(1, scenarioGroup);
            int rowsAffected = pstmt.executeUpdate();

            if (rowsAffected > 0) {
                response.getWriter().println("<script>alert('削除しました');</script>");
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
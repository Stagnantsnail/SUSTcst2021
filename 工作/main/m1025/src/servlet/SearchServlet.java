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
import java.sql.ResultSet;
import java.sql.SQLException;

@WebServlet("/SearchServlet")
public class SearchServlet extends HttpServlet {
    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        String scenarioGroup = request.getParameter("scenario_group");
        try (Connection conn = JDBCutils.getConnection()) {
            String sql = "SELECT SCENARIO_NO, SCENARIO_ILLUSTRATE FROM TB_SCENARIO WHERE SCENARIO_GROUP = ?";
            PreparedStatement pstmt = conn.prepareStatement(sql);
            pstmt.setString(1, scenarioGroup);
            ResultSet rs = pstmt.executeQuery();

            if (rs.next()) {
                String scenarioNo = rs.getString("SCENARIO_NO");
                String scenarioIllustrate = rs.getString("SCENARIO_ILLUSTRATE");

                request.setAttribute("scenario_no", scenarioNo);
                request.setAttribute("scenario_illustrate", scenarioIllustrate);
                request.getRequestDispatcher("index.jsp").forward(request, response);
            } else {
                response.getWriter().println("<script>alert('該当するシナリオが見つかりません');</script>");
                request.getRequestDispatcher("index.jsp").include(request, response);
            }
        } catch (SQLException e) {
            e.printStackTrace();
            response.getWriter().println("<script>alert('データベースエラー');</script>");
            request.getRequestDispatcher("index.jsp").include(request, response);
        }
    }
}
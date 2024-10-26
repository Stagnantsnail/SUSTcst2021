package servlet;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;

@WebServlet("/deleteUpdateServlet")
public class DeleteUpdateServlet extends HttpServlet {
    private static final String DB_URL = "jdbc:oracle:thin:@localhost:1521:orcl";
    private static final String USER = "your_username";
    private static final String PASS = "your_password";

    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        String doType = request.getParameter("doType");
        int stuId = Integer.parseInt(request.getParameter("sid"));

        try (Connection conn = DriverManager.getConnection(DB_URL, USER, PASS)) {
            if ("edit".equals(doType)) {
                // 更新操作
                double grade = Double.parseDouble(request.getParameter("grade"));
                String sql = "UPDATE TB_SCORE SET GRADE = ? WHERE STU_ID = ?";
                try (PreparedStatement stmt = conn.prepareStatement(sql)) {
                    stmt.setDouble(1, grade);
                    stmt.setInt(2, stuId);
                    stmt.executeUpdate();
                }
            } else if ("del".equals(doType)) {
                // 删除操作
                String sql = "DELETE FROM TB_SCORE WHERE STU_ID = ?";
                try (PreparedStatement stmt = conn.prepareStatement(sql)) {
                    stmt.setInt(1, stuId);
                    stmt.executeUpdate();
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
        }

        response.sendRedirect("studentListServlet");
    }
}
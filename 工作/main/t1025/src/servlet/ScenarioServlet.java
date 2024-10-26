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
import java.text.SimpleDateFormat;
import java.util.Date;

@WebServlet("/ScenarioServlet")
public class ScenarioServlet extends HttpServlet {
    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        String scenarioGroup = request.getParameter("scenarioGroup");
        if (scenarioGroup == null || scenarioGroup.isEmpty()) {
            response.setStatus(HttpServletResponse.SC_BAD_REQUEST);
            response.getWriter().write("Scenario Group is required");
            return;
        }

        try (Connection conn = JDBCutils.getConnection()) {
            String sql = "SELECT SCENARIO_NO, SCENARIO_ILLUSTRATE FROM TB_SCENARIO WHERE SCENARIO_GROUP = ?";
            PreparedStatement stmt = conn.prepareStatement(sql);
            stmt.setString(1, scenarioGroup);
            ResultSet rs = stmt.executeQuery();

            if (rs.next()) {
                String scenarioNo = rs.getString("SCENARIO_NO");
                String scenarioIllustrate = rs.getString("SCENARIO_ILLUSTRATE");

                // 更新 UPDATE_DATE
                updateUpdateDate(conn, scenarioGroup);

                response.setContentType("application/json");
                response.setCharacterEncoding("UTF-8");
                response.getWriter().write(String.format("{\"scenarioNo\": \"%s\", \"scenarioIllustrate\": \"%s\"}", scenarioNo, scenarioIllustrate));
            } else {
                response.setStatus(HttpServletResponse.SC_NOT_FOUND);
                response.getWriter().write("Scenario not found");
            }
        } catch (SQLException e) {
            e.printStackTrace();
            response.setStatus(HttpServletResponse.SC_INTERNAL_SERVER_ERROR);
            response.getWriter().write("Internal Server Error");
        }
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        String scenarioGroup = request.getParameter("scenarioGroup");
        String scenarioNo = request.getParameter("scenarioNo");
        String scenarioIllustrate = request.getParameter("scenarioIllustrate");

        if (scenarioGroup == null || scenarioGroup.isEmpty() || scenarioNo == null || scenarioNo.isEmpty() || scenarioIllustrate == null || scenarioIllustrate.isEmpty()) {
            response.setStatus(HttpServletResponse.SC_BAD_REQUEST);
            response.getWriter().write("All fields are required");
            return;
        }

        try (Connection conn = JDBCutils.getConnection()) {
            String sql = "UPDATE TB_SCENARIO SET SCENARIO_NO = ?, SCENARIO_ILLUSTRATE = ?, UPDATE_DATE = ? WHERE SCENARIO_GROUP = ?";
            PreparedStatement stmt = conn.prepareStatement(sql);
            stmt.setString(1, scenarioNo);
            stmt.setString(2, scenarioIllustrate);
            stmt.setDate(3, new java.sql.Date(new Date().getTime()));
            stmt.setString(4, scenarioGroup);

            int rowsUpdated = stmt.executeUpdate();
            if (rowsUpdated > 0) {
                response.getWriter().write("Scenario updated successfully");
            } else {
                response.setStatus(HttpServletResponse.SC_NOT_FOUND);
                response.getWriter().write("Scenario not found");
            }
        } catch (SQLException e) {
            e.printStackTrace();
            response.setStatus(HttpServletResponse.SC_INTERNAL_SERVER_ERROR);
            response.getWriter().write("Internal Server Error");
        }
    }

    private void updateUpdateDate(Connection conn, String scenarioGroup) throws SQLException {
        String sql = "UPDATE TB_SCENARIO SET UPDATE_DATE = ? WHERE SCENARIO_GROUP = ?";
        PreparedStatement stmt = conn.prepareStatement(sql);
        stmt.setDate(1, new java.sql.Date(new Date().getTime()));
        stmt.setString(2, scenarioGroup);
        stmt.executeUpdate();
    }
}
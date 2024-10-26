package dao;

import dto.StudentScore;
import util.JDBCutils;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class StudentScoreDAO {

    public List<StudentScore> getAllStudentScores() {
        List<StudentScore> studentScores = new ArrayList<>();
        String sql = "SELECT ROWNUM AS ID, C.CLASS_NAME, S.STU_NAME, SC.GRADE, CASE WHEN SC.GRADE >= 90 THEN '优秀' " +
                "WHEN SC.GRADE BETWEEN 80 AND 89 THEN '良好' WHEN SC.GRADE BETWEEN 60 AND 79 THEN '及格' ELSE '不及格' END AS REMARK " +
                "FROM TB_CLASS C JOIN TB_STUDENT S ON C.CLASS_ID = S.CLASS_ID JOIN TB_SCORE SC ON S.STU_ID = SC.STU_ID";

        try (Connection conn = JDBCutils.createConnection();
             PreparedStatement ps = conn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                StudentScore score = new StudentScore(
                        rs.getInt("ID"),
                        rs.getString("CLASS_NAME"),
                        rs.getString("STU_NAME"),
                        rs.getDouble("GRADE"),
                        rs.getString("REMARK")
                );
                studentScores.add(score);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return studentScores;
    }

    public boolean deleteScoreById(int id) {
        String sql = "DELETE FROM TB_SCORE WHERE SCORE_ID = ?";
        try (Connection conn = JDBCutils.createConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, id);
            return ps.executeUpdate() > 0;
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return false;
    }
}
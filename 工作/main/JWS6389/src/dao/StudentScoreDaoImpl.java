//package dao;
//
//import dao.StudentScoreDao;
//import dto.StudentScoreDto;
//import utils.JDBCUtils;
//import java.sql.Connection;
//import java.sql.PreparedStatement;
//import java.sql.ResultSet;
//import java.sql.SQLException;
//import java.util.ArrayList;
//import java.util.List;
//
//public class StudentScoreDaoImpl implements StudentScoreDao {
//
//    @Override
//    public List<StudentScoreDto> getStudentList() throws Exception {
//        List<StudentScoreDto> list = new ArrayList<>();
//        Connection conn = null;
//        try {
//            conn = JDBCUtils.getConnection();
//
//            String sql = "SELECT ROW_NUMBER() OVER (ORDER BY s.STU_ID) AS 序号, " +
//                    "c.CLASS_NAME AS 班级, s.STU_NAME AS 姓名, sc.GRADE AS 成绩, " +
//                    "CASE " +
//                    "WHEN sc.GRADE >= 90 THEN '优秀' " +
//                    "WHEN sc.GRADE >= 80 THEN '良好' " +
//                    "WHEN sc.GRADE >= 60 THEN '及格' " +
//                    "ELSE '不及格' " +
//                    "END AS 备注 " +
//                    "FROM TB_STUDENT s " +
//                    "JOIN TB_CLASS c ON s.CLASS_ID = c.CLASS_ID " +
//                    "JOIN TB_SCORE sc ON s.STU_ID = sc.STU_ID " +
//                    "ORDER BY s.STU_ID";
//            PreparedStatement stmt = conn.prepareStatement(sql);
//            ResultSet rs = stmt.executeQuery();
//            while (rs.next()) {
//                StudentScoreDto s = new StudentScoreDto();
//                s.setStuId(rs.getInt("STU_ID"));
//                s.setStuName(rs.getString("姓名"));
//                s.setClassName(rs.getString("班级"));
//                s.setGrade(rs.getDouble("成绩"));
//                s.setRemark(rs.getString("备注"));
//                list.add(s);
//            }
//        } catch (SQLException e) {
//            e.printStackTrace();
//            throw new RuntimeException("查询学生列表时发生错误", e);
//        } finally {
//            JDBCUtils.close(conn);
//        }
//        return list;
//    }
//
//    @Override
//    public List<StudentScoreDto> getClassList() throws Exception {
//        List<StudentScoreDto> list = new ArrayList<>();
//        Connection conn = null;
//        try {
//            conn = JDBCUtils.getConnection();
//
//            String sql = "SELECT CLASS_ID, CLASS_NAME FROM TB_CLASS";
//            PreparedStatement stmt = conn.prepareStatement(sql);
//            ResultSet rs = stmt.executeQuery();
//            while (rs.next()) {
//                StudentScoreDto c = new StudentScoreDto();
//                c.setClassId(rs.getInt("CLASS_ID"));
//                c.setClassName(rs.getString("CLASS_NAME"));
//                list.add(c);
//            }
//        } catch (SQLException e) {
//            e.printStackTrace();
//            throw new RuntimeException("查询班级列表时发生错误", e);
//        } finally {
//            JDBCUtils.close(conn);
//        }
//        return list;
//    }
//}
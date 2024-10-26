package util;

import java.sql.*;

public class JDBCN {

    private static final String USER = "system";
    private static final String PASSWORD = "123";
    private static final String URL = "jdbc:oracle:thin:@localhost:1521/XE";
    private static final String DRIVER = "oracle.jdbc.driver.OracleDriver";

    static {
        try {
            Class.forName(DRIVER);
        } catch (ClassNotFoundException e) {
            e.printStackTrace();
        }
    }

    public static Connection getConnection() throws SQLException {
        return DriverManager.getConnection(URL, USER, PASSWORD);
    }

    public static int getMaxSid(Connection conn) throws SQLException {
        String sql = "SELECT MAX(sid) FROM TB_PRODUCT";
        try (PreparedStatement pstmt = conn.prepareStatement(sql);
             ResultSet rs = pstmt.executeQuery()) {
            if (rs.next()) {
                int maxSid = rs.getInt(1);
                return maxSid == 0 ? 0 : maxSid;
            }
        }
        return 0;
    }

    public static boolean isCodeDuplicate(Connection conn, String code, String cname) throws SQLException {
        String sql = "SELECT COUNT(*) FROM TB_PRODUCT WHERE code = ? AND cname = ?";
        try (PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setString(1, code);
            pstmt.setString(2, cname);
            try (ResultSet rs = pstmt.executeQuery()) {
                if (rs.next()) {
                    return rs.getInt(1) > 0;
                }
            }
        }
        return false;
    }

    public static boolean deleteProduct(Connection conn, String code,String cname) throws SQLException {
        String sql = "DELETE FROM TB_PRODUCT WHERE code = ? and cname = ?";
//        System.out.println(sql);
        try (PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setString(1, code);
            pstmt.setString(2, cname);
            int rowsAffected = pstmt.executeUpdate();
            return rowsAffected > 0;
        }
    }

    public static boolean updateProduct(Connection conn, String code, String sname, String cname, String stype, double score) throws SQLException {
        String sql = "UPDATE TB_PRODUCT SET sname = ?,  stype = ?, score = ? WHERE code = ? and cname = ?";
        try (PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setString(1, sname);
            pstmt.setString(2, stype);
            pstmt.setDouble(3, score);
            pstmt.setString(4, code);
            pstmt.setString(5, cname);
            int rowsAffected = pstmt.executeUpdate();
            return rowsAffected > 0;
        }
    }

    public static void queryAllProducts(Connection conn) throws SQLException {
        String sql = "SELECT * FROM TB_PRODUCT ORDER BY cname DESC, stype DESC, score DESC";
        try (PreparedStatement pstmt = conn.prepareStatement(sql);
             ResultSet rs = pstmt.executeQuery()) {
            while (rs.next()) {
                int sid = rs.getInt("sid");
                String code = rs.getString("code");
                String sname = rs.getString("sname");
                String cname = rs.getString("cname");
                String stype = rs.getString("stype");
                double score = rs.getDouble("score");
                System.out.println("查询结果： 学号=" + code + ", 姓名=" + sname + ", 班级=" + cname + ", 科目=" + stype + ", 分数=" + score);

            }
        }
    }

    static Connection con=null;
    static Statement st=null;
    static ResultSet rs=null;


    public static ResultSet getRs(String sql){
        try {
            getConnection();
            st=con.createStatement();
            rs=st.executeQuery(sql);
        } catch (SQLException throwables) {
            throwables.printStackTrace();
        }
        return  rs;
    }


}
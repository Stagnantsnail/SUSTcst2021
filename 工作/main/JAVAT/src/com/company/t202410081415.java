package com.company;
import java.sql.*;
//import org.junit.platform.commons.function.Try;
public class t202410081415 {
    static {
        try{
            Class.forName("oracle.jdbc.driver.OracleDriver");
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public static Connection getConnection() throws SQLException {
        Connection conn = null;
        try {
            conn =  DriverManager.getConnection("jdbc:oracle:thin:@localhost:1521:orcl","system","123" );
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
        if (conn != null) {
            System.out.println("连接成功");
        }else {
            System.out.println("连接失败");
        }
        return conn;
    }
}



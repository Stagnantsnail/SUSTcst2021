package util;

import java.sql.*;

public class JDBC {
    private static final String USER="system";
    private static final String PASSWORD="123";
    private static final String URL="jdbc:oracle:thin:@localhost:1521/XE";
    private static final String DRIVIER="oracle.jdbc.driver.OracleDriver";

    static Connection con=null;
    static Statement st=null;
    static ResultSet rs=null;

    public static Connection getConnection(){
        try {
            Class.forName(DRIVIER);
            con = DriverManager.getConnection(URL, USER, PASSWORD);
        } catch (ClassNotFoundException e) {
            // TODO Auto-generated catch block
            e.printStackTrace();
        } catch (SQLException e) {
            // TODO Auto-generated catch block
            e.printStackTrace();
        }
        return con;
    }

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

    public static int addEditDel(String sql){
        getConnection();
        int row=0;
        try {
            st=con.createStatement();
            row=st.executeUpdate(sql);
        } catch (SQLException throwables) {
            throwables.printStackTrace();
        }
        return row;
    }
}

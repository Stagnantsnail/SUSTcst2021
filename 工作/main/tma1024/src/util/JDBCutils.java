package util;

import java.sql.*;

public class JDBCutils {
    private static final String USER="system";
    private static final String PASSWORD="123";
    private static final String URL="jdbc:oracle:thin:@localhost:1521/XE";
    private static final String DRIVIER="oracle.jdbc.driver.OracleDriver";


    //创建数据链接
    public static Connection createConnection(){
        Connection con=null;
        try{
            if(con==null||con.isClosed()){
                Class.forName(DRIVIER);
                con= DriverManager.getConnection(URL, USER, PASSWORD);
            }
        }catch (SQLException | ClassNotFoundException e){
            System.out.println("数据库连接出现了问题"+e.getMessage());
        }
        return con;
    }

    //获取查询结果集
    public static ResultSet getSelect(String query){
        Connection con=createConnection();
        ResultSet rs=null;
        try {
            PreparedStatement ps=con.prepareStatement(query);
            rs=ps.executeQuery();
        } catch (SQLException e) {
            System.out.println("查询语句有异常");
        }
        return  rs;
    }

    //获取增删改结果
    public static int getRows(String update){
        int rows=0;
        Connection con=createConnection();
        try {
            PreparedStatement preparedStatement=con.prepareStatement(update);
           rows =preparedStatement.executeUpdate();
        } catch (SQLException throwables) {
            System.out.println("增删改结果有异常");
        }
        return  rows;
    }




    //断开连接
    public static void close(Connection connection,Statement statement,PreparedStatement preparedStatement,ResultSet resultSet){
        try{
            if(resultSet!=null){
                resultSet.close();
            }
            if(preparedStatement!=null){
                preparedStatement.close();
            }
            if(statement!=null){
                statement.close();
            }
            if(connection!=null){
                connection.close();
            }

        }catch (SQLException e){
            e.printStackTrace();
        }
    }

    public static int executeUpdate(String sql, Object... params) {
        Connection con = null;
        PreparedStatement ps = null;
        int rows = 0;
        try {
            con = createConnection();
            ps = con.prepareStatement(sql);
            for (int i = 0; i < params.length; i++) {
                ps.setObject(i + 1, params[i]);
            }
            rows = ps.executeUpdate();
        } catch (Exception e) {
            e.printStackTrace();
        } finally {
            close(con, ps, null);
        }
        return rows;
    }

    public static void close(Connection con, PreparedStatement ps, ResultSet rs) {
        try {
            if (rs != null) rs.close();
            if (ps != null) ps.close();
            if (con != null) con.close();
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
}

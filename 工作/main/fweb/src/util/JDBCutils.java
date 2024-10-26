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


}

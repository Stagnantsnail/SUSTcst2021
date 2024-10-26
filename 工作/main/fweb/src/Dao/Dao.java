package Dao;

import Pojo.Student;
import util.JDBCutils;

import java.sql.*;
import java.util.ArrayList;

public class Dao {

    private Connection connection;
    private Statement statement;
    private PreparedStatement preparedStatement;
    private ResultSet resultSet;



    //查询符合条件的人的信息
    public ArrayList<Student> getList(){
        ArrayList<Student> students=new ArrayList<>();
        try{
            //获得连接对象
            connection=JDBCutils.createConnection();
            //发送SQL
            String sql="select * from students";
            preparedStatement=connection.prepareStatement(sql);
            //执行SQL
            resultSet=preparedStatement.executeQuery();
            //处理查询结果
            while(resultSet.next()){
                Student student=new Student();
                student.setId(resultSet.getString(1));
                student.setName(resultSet.getString(2));
                student.setStudentClass(resultSet.getString(3));
                student.setSubject(resultSet.getString(4));
                student.setScore(resultSet.getDouble(5));
                students.add(student);
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }finally {
            JDBCutils.close(connection,statement,preparedStatement,resultSet);
        }

        return students;
    }


    //增加新个体
    public int add(Student student){
        int rows=0;
        try{
            //获得连接对象
            connection=JDBCutils.createConnection();
            //发送SQL
            String sql="insert into students (id,name,student_class,subject,score) values (?,?,?,?,?)";
            preparedStatement=connection.prepareStatement(sql);
            //执行SQL
            preparedStatement.setString(1,student.getId());
            preparedStatement.setString(2,student.getName());
            preparedStatement.setString(3,student.getStudentClass());
            preparedStatement.setString(4,student.getSubject());
            preparedStatement.setDouble(5,0);

             rows =preparedStatement.executeUpdate();
        } catch (SQLException e) {
            e.printStackTrace();
        }finally {
            JDBCutils.close(connection,statement,preparedStatement,resultSet);
        }

        return rows;
    }



    //根据id单个查询
    public Student getByname(String name){
        Student student=new Student();
        try{
            resultSet=null;
            //获得连接对象
            connection=JDBCutils.createConnection();
            //发送SQL
            String sql="select * from students where name=?";
            preparedStatement=connection.prepareStatement(sql);
            preparedStatement.setString(1,name);
            //执行SQL
            resultSet=preparedStatement.executeQuery();
            //处理查询结果
            while(resultSet.next()){
                student=new Student();
                student.setId(resultSet.getString(1));
                student.setName(resultSet.getString(2));
                student.setStudentClass(resultSet.getString(3));
                student.setSubject(resultSet.getString(4));
                student.setScore(resultSet.getDouble(5));
            }
            System.out.println(student.toString());
        } catch (SQLException e) {
            e.printStackTrace();
        }finally {
            JDBCutils.close(connection,statement,preparedStatement,resultSet);
        }

        return student;
    }


    //根据id单个删除

    //修改个人信息



}

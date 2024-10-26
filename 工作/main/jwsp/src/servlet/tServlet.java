package servlet;

import util.JDBC;
import util.JDBCUtil;

import javax.servlet.annotation.WebServlet;
import java.io.IOException;
import java.io.PrintWriter;
import java.sql.*;
import java.util.ArrayList;

@WebServlet("/tServlet")
public class tServlet extends javax.servlet.http.HttpServlet {
    protected void doPost(javax.servlet.http.HttpServletRequest request, javax.servlet.http.HttpServletResponse response) throws javax.servlet.ServletException, IOException {
        try {
            String us = request.getParameter("usn");
            String ps = request.getParameter("psw");
            String ms = request.getParameter("mes");
            System.out.println(us+","+ps+","+ms);
            response.setCharacterEncoding("text/html;charset=UTF-8");
            response.setContentType("text/html;charset=UTF-8");
            String sql = "select count(*) from T1014 where sid='"+us+"' and psw='"+ps+"'";
            Connection con = JDBCUtil.getConnection();
            Statement st =con.createStatement();
            ResultSet rs = st.executeQuery(sql);
            boolean flag = false;
            while (rs.next()){
                if(rs.getInt(1)>0){
                    flag=true;
                }
            }
            PrintWriter out=response.getWriter();
            if(flag){
                out.print("  <script>\n" +
                        "    alert(\"成功\");\n" +
                        "    window.location=\"index.jsp\"\n" +
                        "  </script>");
            }else {
                out.print("  <script>\n" +
                        "    alert(\"不成功\");\n" +
                        "    window.location=\"index.jsp\"\n" +
                        "  </script>");
            }
        } catch (SQLException throwables) {
            throwables.printStackTrace();
        } finally {
        }
    }

    protected void doGet(javax.servlet.http.HttpServletRequest request, javax.servlet.http.HttpServletResponse response) throws javax.servlet.ServletException, IOException {
        String sql = "SELECT * FROM student";
        ResultSet rs = JDBC.getRs(sql);
        ArrayList<studentDto> list =new ArrayList<studentDto>();
    }
}

package cs.servlet;

import cs.entity.Department;
import cs2020.utils.DbUtil;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.sql.Connection;
import java.sql.SQLException;

@WebServlet(name = "AddServlet", urlPatterns = "/addServlet")
public class AddServlet extends HttpServlet {
    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        // 获取请求参数
        String name = request.getParameter("name");
        String leader = request.getParameter("leader");
        int manpower = Integer.parseInt(request.getParameter("manpower"));
        String duty = request.getParameter("duty");

        // 构造部门对象
        Department department = new Department();
        department.setName(name);
        department.setLeader(leader);
        department.setManpower(manpower);
        department.setDuty(duty);

        // 插入部门数据
        Connection conn = null;
        try {
            conn = DbUtil.getConnection();
            String sql = "insert into department(name, leader, manpower, duty) values(?, ?, ?, ?)";
            int rows = DbUtil.update(conn, sql, name, leader, manpower, duty);
            if (rows > 0) {
                response.sendRedirect("query.jsp");
            } else {
                response.getWriter().write("添加部门失败");
            }
        } finally {
            DbUtil.closeConnection(conn);
        }
    }

    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        doPost(request, response);
    }
}
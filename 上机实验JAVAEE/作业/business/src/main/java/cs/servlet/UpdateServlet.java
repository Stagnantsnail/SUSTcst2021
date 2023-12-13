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

@WebServlet(name = "UpdateServlet", urlPatterns = "/updateServlet")
public class UpdateServlet extends HttpServlet {
    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        // 获取请求参数
        int department_id = Integer.parseInt(request.getParameter("department_id"));
        String name = request.getParameter("name");
        String leader = request.getParameter("leader");
        int manpower = Integer.parseInt(request.getParameter("manpower"));
        String duty = request.getParameter("duty");

        // 构造部门对象
        Department department = new Department();
        department.setDepartment_id(department_id);
        department.setName(name);
        department.setLeader(leader);
        department.setManpower(manpower);
        department.setDuty(duty);


        // 获取数据库连接
        Connection conn = DbUtil.getConnection();

        try {
            // 更新部门信息
            Department.update(conn, department);
            // 重定向到部门列表页面
            response.sendRedirect("listServlet");
        } finally {
            // 关闭数据库连接
            DbUtil.closeConnection(conn);
        }
    }

    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        doPost(request, response);
    }
}
package cs.servlet;

import cs2020.utils.DbUtil;

import cs2020.entity.Department;


import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.sql.Connection;
import java.sql.SQLException;

@WebServlet(name = "DeleteServlet", urlPatterns = "/deleteServlet")
public class DeleteServlet extends HttpServlet {
    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        // 获取请求参数
        int department_id = Integer.parseInt(request.getParameter("department_id"));

        // 获取数据库连接
        Connection conn = DbUtil.getConnection();

        try {
            // 删除部门信息
            Department.delete(conn, department_id);
            // 重定向到部门列表页面
            response.sendRedirect("listServlet");
        } catch (SQLException e) {
            e.printStackTrace();
        } finally {
            // 关闭数据库连接
            DbUtil.closeConnection(conn);
        }
    }

    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        doPost(request, response);
    }
}
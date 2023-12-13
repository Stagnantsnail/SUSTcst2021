package cs.servlet;

import cs.entity.Department;
import cs2020.utils.Pagination;


import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.sql.Connection;
import java.util.List;

import static cs2020.utils.DbUtil.*;

@WebServlet(name = "QueryServlet", urlPatterns = "/queryServlet")
public class QueryServlet extends HttpServlet {
    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        // 获取请求参数
        int offset = Integer.parseInt(request.getParameter("offset"));
        int limit = Integer.parseInt(request.getParameter("limit"));

        // 构造分页对象
        Pagination pagination = null;
        Connection conn = null;
        try {
            conn = getConnection();
            String sql = "select count(*) from department";
            long total = queryScalar(conn, sql);
            sql = "select * from department limit ?, ?";
            List<Department> rows = log(conn, sql, new BeanListHandler(Department.class), offset, limit);
            pagination = new Pagination((int) total, rows);
        } finally {
            closeConnection(conn);
        }
    }

    private List<Department> log(Connection conn, String sql, BeanListHandler beanListHandler, int offset, int limit) {
        return null;
    }


    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        doPost(request, response);
        }

    private class BeanListHandler {
        public BeanListHandler(Class<Department> departmentClass) {
        }
    }
}
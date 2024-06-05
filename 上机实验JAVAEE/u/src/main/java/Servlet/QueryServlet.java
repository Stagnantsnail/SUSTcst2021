package Servlet;

import Entity.Goods;
import Entity.returnDatas;
import Service.GoodsServiceImpl;
import cn.hutool.json.JSONUtil;
import com.alibaba.fastjson.JSONObject;

import javax.servlet.RequestDispatcher;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.io.PrintWriter;
import java.sql.SQLException;
import java.util.HashMap;
import java.util.List;

@WebServlet("/query")
public class QueryServlet extends HttpServlet {
    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        String type = req.getParameter("type");
        String productsName = req.getParameter("productsName");
        System.out.println(type);
        System.out.println(productsName);
        resp.setCharacterEncoding("utf-8");
        int currentPage = Integer.parseInt(req.getParameter("currentPage"));
        int  pageSize= Integer.parseInt(req.getParameter("pageSize"));
        GoodsServiceImpl goodsService = new GoodsServiceImpl();
        try {
            HashMap query = goodsService.query(type,currentPage,pageSize,productsName);
            returnDatas returnDatas = new returnDatas((Long) query.get("total"), query.get("list"));
            String s = JSONObject.toJSONString(returnDatas);
            PrintWriter writer = resp.getWriter();
            writer.print(s);
//            req.getSession().setAttribute("tableData",query.get("list"));
//            req.getSession().setAttribute("total",query.get("total"));
//            RequestDispatcher requestDispatcher = req.getRequestDispatcher("index.jsp");
//            requestDispatcher.forward(req,resp);
        } catch (SQLException throwables) {
            throwables.printStackTrace();
        }


    }


}

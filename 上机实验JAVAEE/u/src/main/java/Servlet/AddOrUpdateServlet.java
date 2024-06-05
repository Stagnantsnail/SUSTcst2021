package Servlet;

import Entity.Goods;

import javax.servlet.RequestDispatcher;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.util.Map;

@WebServlet("/addOrUpdateServlet")
public class AddOrUpdateServlet extends HttpServlet {

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        int style = Integer.parseInt(req.getParameter("style"));
            Goods goods = new Goods();
            req.setCharacterEncoding("UTF-8");
            goods.setId(Long.parseLong(req.getParameter("id")));
            goods.setGoodsName(req.getParameter("goodsName"));
            goods.setPrice(Integer.parseInt(req.getParameter("price")));
            goods.setCreatePlace(req.getParameter("createPlace"));
            goods.setCreateTime(req.getParameter("createTime"));
            goods.setType(req.getParameter("type"));
            goods.setProducer(req.getParameter("producer"));
            req.getSession().setAttribute("addGoods", goods);
            req.getSession().setAttribute("style",style);
            RequestDispatcher requestDispatcher = req.getRequestDispatcher("comfirm.jsp");
            requestDispatcher.forward(req, resp);



    }
}

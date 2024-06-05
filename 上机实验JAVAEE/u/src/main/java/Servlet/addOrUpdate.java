package Servlet;

import Entity.Goods;
import Service.GoodsServiceImpl;

import javax.servlet.RequestDispatcher;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;

@WebServlet("/addOrUpdate")
public class addOrUpdate extends HttpServlet {

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        Goods addGoods = (Goods)req.getSession().getAttribute("addGoods");
        GoodsServiceImpl goodsService = new GoodsServiceImpl();
        int style=(Integer)req.getSession().getAttribute("style");
        if(style==0){
            goodsService.add(addGoods);
            RequestDispatcher requestDispatcher = req.getRequestDispatcher("success.jsp");
            requestDispatcher.forward(req,resp);
        }else {
            System.out.println("ok");
            goodsService.update(addGoods);
            RequestDispatcher requestDispatcher = req.getRequestDispatcher("success.jsp");
            requestDispatcher.forward(req,resp);
        }





    }
}

package com.goos.controller;

import com.goos.Entity.Goods;
import com.goos.Entity.returnDatas;
import com.goos.Entity.user;
import com.goos.Service.GoodsService;
import com.alibaba.fastjson.JSONObject;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseBody;

import javax.servlet.RequestDispatcher;
import javax.servlet.ServletException;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.io.PrintWriter;
import java.sql.SQLException;
import java.util.HashMap;


@Controller
public class BasicController {
    @Autowired
    GoodsService goodsService;
    @RequestMapping("/")
    public String main(){
        return "login";
    }

    @PostMapping("/login")
    @ResponseBody
    public String login(@RequestBody user user){
        if(user.getPassword().equals("1")){
            return "200";
        }
        return "500";
    }

    @RequestMapping("/successLogin")
    public String successLogin(){
       return "index";
    }
    @RequestMapping("/comfirm")
    public String comfirm(){
       return "comfirm";
    }
    @RequestMapping("/success")
    public String success(){
       return "success";
    }


    @RequestMapping("/query")
    public void query(HttpServletRequest req, HttpServletResponse resp) throws IOException {
        String type = req.getParameter("type");
        String productsName = req.getParameter("productsName");
        resp.setCharacterEncoding("utf-8");
        resp.setContentType("text/html; charset=UTF-8");
        int currentPage = Integer.parseInt(req.getParameter("currentPage"));
        int  pageSize= Integer.parseInt(req.getParameter("pageSize"));
        try {
            HashMap query = goodsService.query(type,currentPage,pageSize,productsName);
            returnDatas returnDatas = new returnDatas((Long) query.get("total"), query.get("list"));
            String s = JSONObject.toJSONString(returnDatas);
            PrintWriter writer = resp.getWriter();
            writer.print(s);
        } catch (SQLException throwables) {
            throwables.printStackTrace();
        }
    }

    @RequestMapping("/delete")
    public void delete(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        Long id = Long.parseLong(req.getParameter("id"));
        goodsService.delete(id);
        RequestDispatcher requestDispatcher = req.getRequestDispatcher("success.jsp");
        requestDispatcher.forward(req,resp);

    }

    @PostMapping("/addOrUpdateServlet")
    public void AddOrUpdate(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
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
        RequestDispatcher requestDispatcher = req.getRequestDispatcher("comfirm");
        requestDispatcher.forward(req, resp);
    }

    @RequestMapping("/addOrUpdate")
    protected void addOrUpdate(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        Goods addGoods = (Goods)req.getSession().getAttribute("addGoods");
        int style=(Integer)req.getSession().getAttribute("style");
        if(style==0){
            goodsService.add(addGoods);
            RequestDispatcher requestDispatcher = req.getRequestDispatcher("success");
            requestDispatcher.forward(req,resp);
        }else {
            System.out.println("ok");
            goodsService.update(addGoods);
            RequestDispatcher requestDispatcher = req.getRequestDispatcher("success");
            requestDispatcher.forward(req,resp);
        }
    }
}

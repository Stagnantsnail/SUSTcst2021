package cn.edu.usts.cs2018.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;

@Controller
public class HelloWorldController {

    @RequestMapping(value = "/",method = RequestMethod.GET)
    public String index() {
        //处理代码写在此处。调用Model。
        return "index";
    }

    @GetMapping(value = "/hello")
    public String hello() {
        return "Hello,World";
    }
}

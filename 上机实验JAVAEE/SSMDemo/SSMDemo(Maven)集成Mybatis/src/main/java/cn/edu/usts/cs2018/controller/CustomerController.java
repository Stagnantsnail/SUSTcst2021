package cn.edu.usts.cs2018.controller;

import cn.edu.usts.cs2018.entity.Customer;
import cn.edu.usts.cs2018.service.CustomerService;
import cn.edu.usts.cs2018.service.CustomerServiceImpl;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;

import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.serializer.SerializerFeature;

import javax.annotation.Resource;
import java.util.List;

/**
 * @program: springmvcdemo
 * @description: 客户管理Controller
 * @author: Mr.Lu, DCE, USTS.
 * @create: 2020-04-13 12:55
 **/

@Controller
public class CustomerController {

    @Autowired
    @Resource(name="customerService")
    CustomerServiceImpl service;

    public void setCustomerService(CustomerServiceImpl service) {
        this.service = service;
    }

    @RequestMapping(value = "/viewAllCustomer",method = RequestMethod.GET)
    public  String viewAll() {
        List<Customer> list = service.viewAll();
        String strJSON;
        strJSON = JSON.toJSONString(list);
        System.out.println(strJSON);
        return null;
    }

}

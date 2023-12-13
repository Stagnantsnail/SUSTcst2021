package cn.edu.usts.cs2018.controller;

import cn.edu.usts.cs2018.entity.Customer;
import cn.edu.usts.cs2018.entity.User;
import cn.edu.usts.cs2018.service.CustomerServiceImplforMapper;
import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONObject;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.ResponseBody;

/**
 * @program: ssmdemo
 * @description:
 * @author: Mr.Lu, DCE, USTS.
 * @create: 2020-05-19 22:33
 **/
public class MapperController {

    @Controller
    @RequestMapping("/index")
    public class TestController {

        private Logger logger = LoggerFactory.getLogger(this.getClass());

        @Autowired
        @Qualifier("customerServiceMapper")
        private CustomerServiceImplforMapper testService;


        /*
         * 两个方法
         * 第一个不跳转页面，只会在页面显示出返回值
         * 第二个跳转页面
         *
         * */

        @RequestMapping(value = "/testAction", method = RequestMethod.GET)
        @ResponseBody
        public JSONObject indexTest(String username, String password) {

            Customer cust = testService.login(username, password);

            JSONObject jsonObject = (JSONObject)JSON.toJSON(cust);
            //
            return jsonObject;
        }


        @RequestMapping(value = "/testActionDemo2", method = RequestMethod.GET)
        public String indexTest2() {

            return "home";
        }

    }

}

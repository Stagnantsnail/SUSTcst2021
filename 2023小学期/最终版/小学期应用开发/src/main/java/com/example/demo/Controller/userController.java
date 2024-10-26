package com.example.demo.Controller;

import com.example.demo.Entity.loginData;
import com.example.demo.Entity.user;
import com.example.demo.Result.result;
import com.example.demo.Service.userService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.redis.core.StringRedisTemplate;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import javax.servlet.http.HttpServletRequest;
import javax.validation.Valid;
import java.io.IOException;

@RestController
@RequestMapping("/userController")
@Validated
public class userController {
    @Autowired
    private userService userService;

    /**
     * 注册
     * @param user
     * @return
     */
    @PostMapping("/register")
    public result register(@RequestBody user user){
        System.out.println(user);
        return userService.register(user);

    }

    @PostMapping("/login")
    public result login(@RequestBody @Validated loginData loginData){
        return userService.login(loginData);

    }

    @RequestMapping("/picture")
    public result picture() throws IOException {
        return userService.picture();
    }
    @RequestMapping("/ofMe")
    public result ofMe(){
        return userService.ofMe();
    }

    @RequestMapping("/loginOff")
    public result loginOff(HttpServletRequest httpServletRequest){
        String token = httpServletRequest.getHeader("token");
        return userService.loginOff(token);
    }

    @RequestMapping("/queryCreateName/{id}")
    public result queryCreateName(@PathVariable("id") Long id){
        return userService.queryCreateName(id);
    }


}

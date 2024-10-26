package com.example.demo.Handle;

import cn.hutool.json.JSONUtil;

import com.example.demo.Result.result;
import org.springframework.http.HttpStatus;
import org.springframework.security.core.AuthenticationException;
import org.springframework.security.web.AuthenticationEntryPoint;
import org.springframework.stereotype.Component;

import javax.servlet.ServletException;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;

/**认证失败处理器*/
@Component
public class authenticationEntityPointImpl implements AuthenticationEntryPoint {
    @Override
    public void commence(HttpServletRequest request, HttpServletResponse response, AuthenticationException authException) throws IOException, ServletException {
        System.out.println("进入认证失败处理器");
        result respResult = result.fail(HttpStatus.UNAUTHORIZED.value(), "用户名或密码错误");
        String s = JSONUtil.toJsonStr(respResult);
        response.setContentType("application/json");
        response.setCharacterEncoding("utf-8");
        response.setStatus(200);
        response.getWriter().print(s);
    }
}

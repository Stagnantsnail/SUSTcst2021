
package com.example.demo.Filter;
import cn.hutool.json.JSONObject;
import cn.hutool.json.JSONUtil;

import com.example.demo.Constant.redisConstant;
import com.example.demo.Entity.userDetail;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.redis.core.StringRedisTemplate;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Component;
import org.springframework.util.AntPathMatcher;
import org.springframework.util.StringUtils;
import org.springframework.web.filter.OncePerRequestFilter;
import javax.servlet.FilterChain;
import javax.servlet.ServletException;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.nio.file.PathMatcher;
import java.util.concurrent.TimeUnit;
import java.util.stream.Stream;


@Component
public class AuthenticationTokenFilter extends OncePerRequestFilter {
    @Autowired
    private StringRedisTemplate stringRedisTemplate;
    //排除路径
    private final String[] strs={"/userController/picture","/userController/login","/userController/register","ActivityListController/queryAll"};

    /**
     * 不过滤哪些请求
     * @param request
     * @return
     * @throws ServletException
     */
    @Override
    protected boolean shouldNotFilter(HttpServletRequest request) throws ServletException {
        System.out.println("进入");
        //进行请求过滤
//        return new AntPathMatcher().match("/userController/picture",request.getRequestURI());
        return Stream.of(strs).anyMatch(x->{
            return new AntPathMatcher().match(x,request.getRequestURI());
        });
    }

    @Override
    protected void doFilterInternal(HttpServletRequest request, HttpServletResponse response, FilterChain filterChain) throws ServletException, IOException {
        //获取token
        System.out.println("进入自定义认证过滤器");
        String token = request.getHeader("token");
        if(!StringUtils.hasText(token)){
            //放行(可能未登录，后面还有过滤器)
            filterChain.doFilter(request,response);
            //确保返回数据时不会执行后面的代码
            return;
        }
        //通过token查询redis
        String userString = stringRedisTemplate.opsForValue().get(redisConstant.TOKEN_KEY+token);
        System.out.println("------------");
        System.out.println("u"+userString);
        if(!StringUtils.hasText(userString)){
            //查不到数据
            throw new RuntimeException("用户未登录");
        }
        stringRedisTemplate.opsForValue().set(redisConstant.TOKEN_KEY+token,userString,30, TimeUnit.MINUTES);

        userDetail userDetail = JSONUtil.toBean(userString, userDetail.class);
        System.out.println(userDetail);
        //ToDo 获取权限信息封装到Authentication中
        //存入SecurityContextHolder
        UsernamePasswordAuthenticationToken usernamePasswordAuthenticationToken = new UsernamePasswordAuthenticationToken(userDetail, null, userDetail.getAuthorities());
        SecurityContextHolder.getContext().setAuthentication(usernamePasswordAuthenticationToken);
        //放行
        filterChain.doFilter(request,response);


    }
}


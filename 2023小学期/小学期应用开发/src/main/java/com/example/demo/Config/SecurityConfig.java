package com.example.demo.Config;

import com.example.demo.Filter.AuthenticationTokenFilter;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.config.annotation.authentication.configuration.AuthenticationConfiguration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.config.http.SessionCreationPolicy;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.AuthenticationEntryPoint;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.web.authentication.UsernamePasswordAuthenticationFilter;
import org.springframework.web.bind.annotation.CrossOrigin;



@Configuration
//添加security过滤器
@EnableWebSecurity
//跨域
@CrossOrigin
public class SecurityConfig{
    @Autowired
    private AuthenticationTokenFilter authenticationTokenFilter;
    @Autowired
    private AuthenticationEntryPoint authenticationEntryPoint;
    @Bean
    SecurityFilterChain filterChain(HttpSecurity http) throws Exception {
        return http
                // 基于 token，不需要 csrf
                .csrf().disable()
                // 基于 token，不需要 session
                .sessionManagement().sessionCreationPolicy(SessionCreationPolicy.STATELESS).and()
                // 设置 处理认证失败、鉴权失败处理器
                .exceptionHandling().authenticationEntryPoint(authenticationEntryPoint).and()
                // 下面开始设置权限
                .authorizeRequests(authorize -> authorize
                        // 请求放开(登录未登录都可以访问)
                        .antMatchers("/ofMe","/ActivityListController/queryAll").permitAll()
                        //可以匿名访问(未登录)，已登录不能访问
                        .antMatchers("/userController/login","/userController/register","/userController/picture").anonymous()
                        // 其他地址的访问均需验证权限
                        .anyRequest().authenticated()
                )
//                // 添加认证过滤器，过滤器在用户名密码认证过滤器之前
                .addFilterBefore(authenticationTokenFilter, UsernamePasswordAuthenticationFilter.class)
//                // 认证用户时用户信息加载配置，注入springAuthUserService
//                .userDetailsService(xxxAuthUserService)
                .build();

    }
    //SpringSecurity内置的密码编码器，用来加密密码
    @Bean
    public PasswordEncoder passwordEncoder(){
        return new BCryptPasswordEncoder();
    }

    @Bean
    public AuthenticationManager authenticationManager(AuthenticationConfiguration authenticationConfiguration) throws Exception {
        return authenticationConfiguration.getAuthenticationManager();
    }

}

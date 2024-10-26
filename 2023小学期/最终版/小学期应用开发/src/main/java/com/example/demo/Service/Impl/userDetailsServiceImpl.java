package com.example.demo.Service.Impl;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.example.demo.Entity.user;
import com.example.demo.Entity.userDetail;
import com.example.demo.mapper.userMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Component;

@Component
public class userDetailsServiceImpl implements UserDetailsService {
    @Autowired
    private userMapper userMapper;
    /**
     * 通过security提供的方法登录，会自动调用此方法
     * @param username
     * @return
     * @throws UsernameNotFoundException
     */
    @Override
    public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
        //查询数据库
        LambdaQueryWrapper<user> userLambdaQueryWrapper = new LambdaQueryWrapper<>();
        LambdaQueryWrapper<user> eq = userLambdaQueryWrapper.eq(user::getUsername, username);
        user user = userMapper.selectOne(eq);
        System.out.println("--------------------------");
        if(user==null){
            throw new UsernameNotFoundException("用户名不存在");
        }
        //封装
        userDetail userDetail = new userDetail();
        userDetail.setUser(user);
        return userDetail;
    }
}

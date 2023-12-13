package com.example.demo.Service.Impl;

import cn.hutool.core.util.StrUtil;
import cn.hutool.json.JSONUtil;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.example.demo.Constant.redisConstant;
import com.example.demo.Entity.loginData;
import com.example.demo.Entity.user;
import com.example.demo.Entity.userDetail;
import com.example.demo.mapper.userMapper;
import com.example.demo.Result.ImageCaptchaResult;
import com.example.demo.Result.result;
import com.example.demo.Service.userService;
import com.example.demo.pojo.ImageCaptchaParams;
import com.example.demo.utils.ImageCaptchaUtil;
import com.example.demo.utils.threadLocalUtil;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.redis.core.StringRedisTemplate;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.io.IOException;
import java.util.UUID;
import java.util.concurrent.TimeUnit;

@Service
public class userServiceImpl extends ServiceImpl<userMapper, user> implements userService {

    @Autowired
    private PasswordEncoder passwordEncoder;
    @Autowired
    private StringRedisTemplate stringRedisTemplate;
    @Autowired
    private userMapper userMapper;

    @Autowired
    private AuthenticationManager authenticationManager;
    @Override
    public result register(user u) {
        //查询数据库
        LambdaQueryWrapper<com.example.demo.Entity.user> userLambdaQueryWrapper = new LambdaQueryWrapper<>();
        userLambdaQueryWrapper.eq(user::getUsername,u.getUsername());
        user user = userMapper.selectOne(userLambdaQueryWrapper);
        if(user!=null){
            return result.fail("账号已存在");
        }
        if(!u.getPhone().matches("^1\\d{10}$")){
            return result.fail("手机号格式错误");
        }
        //密码加密
        String encode = passwordEncoder.encode(u.getPassword());
        //创建用户
        u.setPassword(encode);
        int insert = userMapper.insert(u);
        return result.success();
    }

    @Override
    public result login(loginData loginData) {
        //判断验证码是否正确
        String s = stringRedisTemplate.opsForValue().get(redisConstant.CAPTCHA_KEY);
        System.out.println(s);
        //验证码为空
        if(StrUtil.isBlank(s)){
            return result.fail("验证码超时");
        }
        if(!loginData.getCaptcha().equalsIgnoreCase(s)){
            return result.fail("验证码错误");
        }
        UsernamePasswordAuthenticationToken usernamePasswordAuthenticationToken = new UsernamePasswordAuthenticationToken(loginData.getUsername(), loginData.getPassword());
        Authentication authenticate = authenticationManager.authenticate(usernamePasswordAuthenticationToken);

        //成功
        //生成token
        String token = UUID.randomUUID().toString();
        //用户信息存入redis
        stringRedisTemplate.opsForValue().set(redisConstant.TOKEN_KEY+token, JSONUtil.toJsonStr(authenticate.getPrincipal()),30,TimeUnit.MINUTES);

        return result.success(token);
    }

    @Override
    public result picture() throws IOException {
        ImageCaptchaResult base64ForWeb = ImageCaptchaUtil.createBase64ForWeb(new ImageCaptchaParams());
        String code = base64ForWeb.getWords();
        //将验证码存入redis,设置时长2min
        stringRedisTemplate.opsForValue().set(redisConstant.CAPTCHA_KEY,code,2, TimeUnit.MINUTES);
        return result.success(base64ForWeb.getReturnContent());
    }

    @Override
    public result ofMe() {
        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
        userDetail userD = (userDetail)authentication.getPrincipal();
        user user = userD.getUser();
        user one = query().eq("username", user.getUsername()).one();
        one.setPassword(null);
        return result.success(one);
    }

    @Override
    public result queryCreateName(Long id) {
        user u = userMapper.selectById(id);
        u.setPassword(null);
        return result.success(u);
    }

    @Override
    public result loginOff(String token) {
        Boolean delete = stringRedisTemplate.delete(redisConstant.TOKEN_KEY + token);
        return result.success();
    }


}

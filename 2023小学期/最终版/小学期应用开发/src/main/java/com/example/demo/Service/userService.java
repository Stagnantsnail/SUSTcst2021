package com.example.demo.Service;

import com.baomidou.mybatisplus.extension.service.IService;
import com.example.demo.Entity.loginData;
import com.example.demo.Entity.user;
import com.example.demo.Result.result;

import java.io.IOException;

public interface userService extends IService<user> {
    result register(user user);

    result login(loginData loginData);

    result picture() throws IOException;

    result ofMe();

    result queryCreateName(Long id);

    result loginOff(String token);
}

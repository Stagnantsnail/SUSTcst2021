package com.example.demo.Service;

import com.baomidou.mybatisplus.extension.service.IService;
import com.example.demo.Entity.actRegister;
import com.example.demo.Result.result;

public interface activityRegisterService extends IService<actRegister> {
    result queryRegisterNum(Long id);

    result queryRegisterState(Long actId,Long userId);

    result registerActivity(Long actId, Long userId);

    result queryRegisterPeople(Long actId);

    result isAgree(Long actId, Long userId, Integer state);

    result queryWaitingHandle(Long userId);

    result queryWaitingStart(Long userId);

    result queryEndAct(Long userId);

    result queryMyCreated(Long userId);
}

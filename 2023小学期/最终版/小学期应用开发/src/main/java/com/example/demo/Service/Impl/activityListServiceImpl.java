package com.example.demo.Service.Impl;

import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.example.demo.Entity.actDetail;
import com.example.demo.Entity.actRegister;
import com.example.demo.mapper.activityListMapper;
import com.example.demo.mapper.activityRegisterMapper;
import com.example.demo.Result.result;
import com.example.demo.Service.activityListService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.Date;
import java.util.List;

@Service
public class activityListServiceImpl extends ServiceImpl<activityListMapper, actDetail> implements activityListService {
    @Autowired
    private activityListMapper activityListMapper;
    @Autowired
    private activityRegisterMapper activityRegisterMapper;
    @Override
    public result queryAll() {
        List<actDetail> actDetails = activityListMapper.selectList(null);
        return result.success(actDetails);
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public result add(actDetail actDetail) {
        int insert = activityListMapper.insert(actDetail);
        //报名表添加
        actRegister actRegister = new actRegister();
        actRegister.setActId(actDetail.getActId());
        actRegister.setUserId(actDetail.getCreateId());
        actRegister.setState(0);
        actRegister.setRTime(new Date());
        int insert1 = activityRegisterMapper.insert(actRegister);
        return result.success();
    }

    @Override
    public result queryActById(Long actId) {
        actDetail actDetail = activityListMapper.selectById(actId);
        return result.success(actDetail);
    }

    @Override
    public result queryNeedingHandle(Long userId) {
        List<actDetail> actDetails = activityListMapper.queryNeedingHandle(userId);
        return result.success(actDetails);
    }

    @Override
    public result queryNeedingpay(Long userId) {
        List<actDetail> actDetails = activityListMapper.queryNeedingpay(userId);
        return result.success(actDetails);
    }


}

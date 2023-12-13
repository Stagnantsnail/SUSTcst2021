package com.example.demo.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.example.demo.Controller.ActivityListController;
import com.example.demo.Entity.actDetail;
import com.example.demo.Entity.actRegister;
import com.example.demo.Entity.registerPeoples;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.util.List;

@Mapper
public interface activityRegisterMapper extends BaseMapper<actRegister> {
    List<registerPeoples> queryRegisterPeople(@Param("actId") Long actId);

    void setDisAgree(@Param("actId") Long actId);

    List<actDetail> queryWaitingStart(@Param("userId") Long userId);

    List<actDetail> queryWaitingHandle(@Param("userId") Long userId);

    List<actDetail> queryEndAct(@Param("userId") Long userId);

    List<actDetail> queryMyCreated(@Param("userId") Long userId);
}

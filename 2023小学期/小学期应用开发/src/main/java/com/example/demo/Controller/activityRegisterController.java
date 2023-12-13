package com.example.demo.Controller;

import com.example.demo.Result.result;
import com.example.demo.Service.activityListService;
import com.example.demo.Service.activityRegisterService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/activityRegisterController")
public class activityRegisterController {
    @Autowired
    private activityRegisterService activityRegisterService;
    @RequestMapping("/queryRegisterNum/{id}")
    public result queryRegisterNum(@PathVariable("id") Long id){
        return activityRegisterService.queryRegisterNum(id);
    }
    //查询报名状态
    @GetMapping("/queryRegisterState")
    public result queryRegisterState(Long actId,Long userId){
        return activityRegisterService.queryRegisterState(actId,userId);
    }
    //报名活动
    @GetMapping("/registerActivity")
    public result registerActivity(Long actId,Long userId){
        return activityRegisterService.registerActivity(actId,userId);
    }
    //查询报名人
    @GetMapping("/queryRegisterPeople/{id}")
    public result queryRegisterPeople(@PathVariable("id") Long actId){
        return activityRegisterService.queryRegisterPeople(actId);
    }
    //是否同意报名
    @GetMapping("/isAgree")
    public result isAgree(Long actId,Long userId,Integer state) {
        return activityRegisterService.isAgree(actId, userId, state);
    }
    //查询我的活动-报名待审核
    @GetMapping("/queryWaitingHandle/{id}")
    public result queryWaitingHandle(@PathVariable("id") Long userId){
        return activityRegisterService.queryWaitingHandle(userId);
    }
    //查询我的活动-未开始
    @GetMapping("/queryWaitingStart/{id}")
    public result queryWaitingStart(@PathVariable("id") Long userId){
        return activityRegisterService.queryWaitingStart(userId);
    }
    //查询我的活动-已结束
    @GetMapping("/queryEndAct/{id}")
    public result queryEndAct(@PathVariable("id") Long userId){
        return activityRegisterService.queryEndAct(userId);
    }
    //查询我的活动-我创建的
    @GetMapping("/queryMyCreated/{id}")
    public result queryMyCreated(@PathVariable("id") Long userId){
        return activityRegisterService.queryMyCreated(userId);
    }
}

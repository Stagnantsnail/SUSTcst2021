package com.example.demo.Controller;

import com.example.demo.Entity.actDetail;
import com.example.demo.Result.result;
import com.example.demo.Service.activityListService;
import com.example.demo.Service.userService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/ActivityListController")
public class ActivityListController {
    @Autowired
    private activityListService activityListService;

    /**
     * 查询所有活动list
     * @return
     */
    @RequestMapping("/queryAll")
    public result queryAll(){
        return activityListService.queryAll();
    }
    /**
     * 增加活动
     * @return
     */
    @PostMapping("/add")
    public result add(@RequestBody actDetail actDetail){
        return activityListService.add(actDetail);
    }
 /**
     * 查询活动状态
     * @return
     */
    @GetMapping("/queryActById/{actId}")
    public result queryActById(@PathVariable("actId") Long actId){
        return activityListService.queryActById(actId);
    }
    /**
     * 查询还有成员需要我审核的活动
     * @return
     */
    @GetMapping("/queryNeedingHandle/{userId}")
    public result queryNeedingHandle(@PathVariable("userId") Long userId){
        return activityListService.queryNeedingHandle(userId);
    }

    /**
     * 查询还有成员需要我审核的活动
     * @return
     */
    @GetMapping("/queryNeedingpay/{userId}")
    public result queryNeedingpay(@PathVariable("userId") Long userId){
        return activityListService.queryNeedingpay(userId);
    }


}

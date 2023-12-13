package com.example.demo.utils;

import cn.hutool.core.util.ObjectUtil;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.example.demo.Entity.actDetail;
import com.example.demo.Entity.userDetail;
import com.example.demo.Result.result;
import com.example.demo.mapper.activityListMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Component;

@Component
public class globalUtils {
    @Autowired
    private activityListMapper activityListMapper;
    /**
     * 查询某活动是否是某人创建的
     * @param actId
     * @return
     */

    public  actDetail isNotCreated(Long actId,Long userId){
        LambdaQueryWrapper<actDetail> wrapper = new LambdaQueryWrapper<>();
        wrapper.eq(actDetail::getActId, actId).eq(actDetail::getCreateId, userId);
        actDetail actDetail = activityListMapper.selectOne(wrapper);
        System.out.println(actDetail);
        return actDetail;
    }

    public  Long getLoginId(){
        userDetail userDetail=(userDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
        Long userId = userDetail.getUser().getUserId();
        return userId;
    }
}

package com.example.demo.Service;

import com.baomidou.mybatisplus.extension.service.IService;
import com.example.demo.Entity.actDetail;
import com.example.demo.Result.result;
import org.springframework.stereotype.Repository;

public interface activityListService extends IService<actDetail> {
    result queryAll();

    result add(actDetail actDetail);


    result queryActById(Long actId);

    result queryNeedingHandle(Long userId);

    result queryNeedingpay(Long userId);
}

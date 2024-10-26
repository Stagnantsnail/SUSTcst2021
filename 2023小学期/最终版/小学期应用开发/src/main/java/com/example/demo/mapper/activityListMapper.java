package com.example.demo.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.example.demo.Entity.actDetail;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface activityListMapper extends BaseMapper<actDetail> {
    List<actDetail> queryNeedingHandle(Long userId);

    List<actDetail> queryNeedingpay(Long userId);
}

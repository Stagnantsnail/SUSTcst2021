package com.example.demo.Service.Impl;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.example.demo.Entity.notice;
import com.example.demo.Result.result;
import com.example.demo.Service.noticeService;
import com.example.demo.mapper.noticeMapper;
import lombok.Setter;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class noticeServiceImpl extends ServiceImpl<noticeMapper, notice> implements noticeService {
    @Autowired
    private noticeMapper noticeMapper;

    @Override
    public result queryAllNotice(Long userId) {
        LambdaQueryWrapper<notice> wrapper = new LambdaQueryWrapper<>();
        wrapper.eq(notice::getReceiveId,userId).orderByDesc(notice::getCreateTime);
        List<notice> notices = noticeMapper.selectList(wrapper);
        return result.success(notices);
    }

    @Override
    public result haveRead(Long id) {
        update().eq("id",id).set("state",0).update();
        return result.success();
    }
}

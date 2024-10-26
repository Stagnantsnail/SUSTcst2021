package com.example.demo.Service.Impl;

import cn.hutool.core.util.ObjectUtil;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.example.demo.Entity.*;
import com.example.demo.Service.noticeService;
import com.example.demo.mapper.activityListMapper;
import com.example.demo.mapper.activityRegisterMapper;
import com.example.demo.Result.result;
import com.example.demo.Service.activityRegisterService;
import com.example.demo.mapper.noticeMapper;
import com.example.demo.mapper.userMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.List;

@Service
public class .activityRegisterServiceImpl extends ServiceImpl<activityRegisterMapper, actRegister> implements activityRegisterService {
    @Autowired
    private activityRegisterMapper activityRegisterMapper;
    @Autowired
    private activityListMapper activityListMapper;
    @Autowired
    private noticeMapper noticeMapper;
    @Autowired
    private userMapper userMapper;
    @Override
    public result queryRegisterNum(Long id) {
        LambdaQueryWrapper<actRegister> actRegisterLambdaQueryWrapper = new LambdaQueryWrapper<>();
        actRegisterLambdaQueryWrapper.eq(actRegister::getActId,id);
        Long count = activityRegisterMapper.selectCount(actRegisterLambdaQueryWrapper);
        return result.success(count);
    }

    @Override
    public result queryRegisterState(Long actId,Long userId) {
        LambdaQueryWrapper<actRegister> actRegisterLambdaQueryWrapper = new LambdaQueryWrapper<>();
        actRegisterLambdaQueryWrapper.eq(actRegister::getUserId,userId)
        .eq(actRegister::getActId,actId);
        actRegister actRegister = activityRegisterMapper.selectOne(actRegisterLambdaQueryWrapper);
        return result.success(actRegister);
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public result registerActivity(Long actId, Long userId) {

        //查询是否是报名时间
        Date date = new Date();
        actDetail actDetail = activityListMapper.selectById(actId);
        if(actDetail==null){
            return result.fail("活动不存在");
        }
        if(date.compareTo(actDetail.getRStartTime())==-1 || date.compareTo(actDetail.getREndTime())==1){
            return result.fail("不在报名时间内");
        }
        //查询是否可以报名（团长强制结束）
        if(actDetail.getState()==1){
            return result.fail("报名结束");
        }
        //查询是否报名过
        LambdaQueryWrapper<actRegister> actRegisterLambdaQueryWrapper = new LambdaQueryWrapper<>();
        actRegisterLambdaQueryWrapper.eq(actRegister::getActId,actId)
                .eq(actRegister::getUserId,userId);
        actRegister actRegister1 = activityRegisterMapper.selectOne(actRegisterLambdaQueryWrapper);
        if(ObjectUtil.isNotNull(actRegister1)){
            return result.fail("已经报名过了");
        }
        //查询是否满员
        LambdaQueryWrapper<actRegister> wrapper = new LambdaQueryWrapper<>();
        wrapper.eq(actRegister::getActId,actId).ne(actRegister::getState,1);
        Long count = activityRegisterMapper.selectCount(wrapper);

        if(actDetail.getMaxCount()!=0&&count>=actDetail.getMaxCount()){
            return result.fail("报名人数已满");
        }
        //可以报名
        //在报名表中添加
        actRegister actRegister = new actRegister();
        actRegister.setActId(actId);
        actRegister.setUserId(userId);
        actRegister.setState(2);

//        String format = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss").format(date);
        actRegister.setRTime(date);
        int insert = activityRegisterMapper.insert(actRegister);

        //在消息表中添加
        String formatDate = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss").format(date);
        user user = userMapper.selectById(userId);
        notice n = notice.builder()
                .type(1)
                .content(user.getName() + "报名" + formatDate + "的" + actDetail.getActName() + ",请尽快审核")
                .receiveId(actDetail.getCreateId())
                .createTime(new Date())
                .state(1).build();
        noticeMapper.insert(n);
        return result.success();
    }

    @Override
    public result queryRegisterPeople(Long actId) {
        List<registerPeoples> registerPeoples = activityRegisterMapper.queryRegisterPeople(actId);
        return result.success(registerPeoples);
    }

    @Override
    public result isAgree(Long actId, Long userId, Integer state) {
        //查询是否有权限
        actDetail actDetail = activityListMapper.selectById(actId);
        userDetail userDetail =(userDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
        Long loginId = userDetail.getUser().getUserId();
        if(loginId!=actDetail.getCreateId()){
            return result.fail("没有权限");
        }
        //修改
        boolean r = update().eq("user_id",userId).eq("act_id",actId).set("state", state).update();
        //消息表中添加
        Date date = new Date();
        String formatDate = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss").format(date);
        user user = userMapper.selectById(userId);
        String agreeNotice="您报名的" + formatDate + "的" + actDetail.getActName() + "已被同意";
        String disAgreeNotice="您报名的" + formatDate + "的" + actDetail.getActName() + "已被拒绝";
        notice n = notice.builder()
                .type(0)
                .content(state==0?agreeNotice:disAgreeNotice)
                .receiveId(userId)
                .createTime(new Date())
                .state(1).build();
        noticeMapper.insert(n);
        return result.success();
    }

    @Override
    public result queryWaitingHandle(Long userId) {
        List<actDetail> actDetails = activityRegisterMapper.queryWaitingHandle(userId);
        return result.success(actDetails);
    }

    @Override
    public result queryWaitingStart(Long userId) {
        List<actDetail> actDetails = activityRegisterMapper.queryWaitingStart(userId);
        return result.success(actDetails);
    }

    @Override
    public result queryEndAct(Long userId) {
        List<actDetail> actDetails = activityRegisterMapper.queryEndAct(userId);
        return result.success(actDetails);
    }

    @Override
    public result queryMyCreated(Long userId) {
        List<actDetail> actDetails = activityRegisterMapper.queryMyCreated(userId);
        return result.success(actDetails);
    }
}

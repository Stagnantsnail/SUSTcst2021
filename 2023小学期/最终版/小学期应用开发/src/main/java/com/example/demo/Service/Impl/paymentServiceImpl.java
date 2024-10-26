package com.example.demo.Service.Impl;

import cn.hutool.core.util.ObjectUtil;
import com.alibaba.excel.EasyExcel;
import com.alibaba.excel.support.ExcelTypeEnum;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.toolkit.CollectionUtils;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.example.demo.Entity.*;
import com.example.demo.Entity.vo.paymentVo;
import com.example.demo.Service.activityListService;
import com.example.demo.Service.activityRegisterService;
import com.example.demo.mapper.activityListMapper;
import com.example.demo.mapper.activityRegisterMapper;
import com.example.demo.mapper.noticeMapper;
import com.example.demo.mapper.paymentMapper;
import com.example.demo.Result.result;
import com.example.demo.Service.paymentService;
import com.example.demo.utils.globalUtils;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import javax.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.io.UnsupportedEncodingException;
import java.net.URLEncoder;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.List;

@Service
public class paymentServiceImpl extends ServiceImpl<paymentMapper, payment> implements paymentService {
    @Autowired
    private paymentMapper paymentMapper;
    @Autowired
    private activityListMapper activityListMapper;
    @Autowired
    private activityListService activityListService;
    @Autowired
    private activityRegisterMapper activityRegisterMapper;
    @Autowired
    private activityRegisterService activityRegisterService;
    @Autowired
    private noticeMapper noticeMapper;
    @Autowired
    private globalUtils globalUtils;
    @Override
    public result collectMoney(Long actId) {
        Long loginId = globalUtils.getLoginId();
        actDetail actDetail = globalUtils.isNotCreated(actId,loginId);
        //查看是否有操作权限
        if(actDetail==null){
            return result.fail("你没有此权限");
        }
        //设置报名截止
        boolean update = activityListService.update().eq("act_id", actId).set("state", 1).update();
        //将审核中的人员全部设置为不同意
        activityRegisterMapper.setDisAgree(actId);
        //判断活动是否需要基本费用
        if(actDetail.getPrice()==0){
            return result.success();
        }
        //需要基本费用

        //获取所有已加入人数
        LambdaQueryWrapper<actRegister> queryWrapper = new LambdaQueryWrapper<>();
        queryWrapper.eq(actRegister::getActId,actId)
                .eq(actRegister::getState,0);
        List<actRegister> actRegisters = activityRegisterMapper.selectList(queryWrapper);

        Date date = new Date();
        //添加进支付列表
        for(actRegister a:actRegisters){
            payment pay = payment.builder()
                    .actId(actId)
                    .userId(a.getUserId())
                    .price(actDetail.getPrice())
                    .state(a.getUserId()==loginId?0:1)
                    .notice("活动基本费用")
                    .createTime(date)
                    .payTime(a.getUserId()==loginId?date:null)
                    .build();
            paymentMapper.insert(pay);
            //TODO 给成员发送消息
            String formatDate = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss").format(date);
            notice n = notice.builder()
                    .type(2)
                    .content(formatDate+"的"+actDetail.getActName()+"您有未缴费账单,请立即缴费")
                    .receiveId(a.getUserId())
                    .createTime(new Date())
                    .state(1).build();
            noticeMapper.insert(n);

        }
        return result.success();
    }

    @Override
    public result queryAllPaymentData(Long actId, Long userId) {
        List<paymentVo> paymentVos = paymentMapper.queryAllPaymentData(actId, userId);
        return result.success(paymentVos);
    }

    @Override
    @Transactional
    public result addPayment(payment p) {
        //查询活动名称
        actDetail actDetail = activityListMapper.selectById(p.getActId());
        p.setCreateTime(new Date());
        p.setState(1);
        int insert = paymentMapper.insert(p);
        //TODO 提醒缴纳人
        Date date = new Date();
        String formatDate = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss").format(date);
        notice n = notice.builder()
                .type(2)
                .content(formatDate+"的"+actDetail.getActName()+"您有追加缴费账单,请尽快缴费")
                .receiveId(p.getUserId())
                .createTime(new Date())
                .state(1).build();
        noticeMapper.insert(n);

        return result.success();
    }

    @Override
    public result queryFinishedPayment(Long actId, Long userId) {
        LambdaQueryWrapper<payment> wrapper = new LambdaQueryWrapper<>();
        wrapper.eq(payment::getActId,actId)
                .eq(payment::getUserId,userId)
                .eq(payment::getState,0);
        List<payment> payments = paymentMapper.selectList(wrapper);
        return result.success(payments);
    }

    @Override
    public result queryWaitingPayment(Long actId, Long userId) {
        LambdaQueryWrapper<payment> wrapper = new LambdaQueryWrapper<>();
        wrapper.eq(payment::getActId,actId)
                .eq(payment::getUserId,userId)
                .eq(payment::getState,1);
        List<payment> payments = paymentMapper.selectList(wrapper);
        return result.success(payments);
    }

    @Override
    public result pay(Long id) {
        boolean update = update().eq("id", id)
                .set("state", 0)
                .set("pay_time",new Date())
                .update();

        return result.success();
    }

    @Override
    public void export(Long actId,HttpServletResponse response) {
        try {
            this.setExcelResponseProp(response, "用户列表");
            List<paymentVo> payments = this.getPayment(actId);
            EasyExcel.write(response.getOutputStream())
                    .head(paymentVo.class)
                    .excelType(ExcelTypeEnum.XLSX)
                    .sheet("活动账单")
                    .doWrite(payments);
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }

    @Override
    public result remindPayment(Long actId, Long userId) {
        //查询是否有未缴费账单
        LambdaQueryWrapper<payment> queryWrapper = new LambdaQueryWrapper<>();
        queryWrapper.eq(payment::getActId,actId)
                .eq(payment::getUserId,userId)
                .eq(payment::getState,1);
        List<payment> payments = paymentMapper.selectList(queryWrapper);
        if(CollectionUtils.isEmpty(payments)){
            return result.success();
        }
        //有未缴费账单
        actDetail actDetail = activityListMapper.selectById(actId);
        Date date = new Date();
        String formatDate = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss").format(date);
        notice n = notice.builder()
                .type(2)
                .content(formatDate+"的"+actDetail.getActName()+"您有未缴费账单,请立即缴费")
                .receiveId(userId)
                .createTime(new Date())
                .state(1).build();
        noticeMapper.insert(n);
        return null;
    }

    /**
     * 设置响应结果
     *
     * @param response    响应结果对象
     * @param rawFileName 文件名
     * @throws UnsupportedEncodingException 不支持编码异常
     */
    private void setExcelResponseProp(HttpServletResponse response, String rawFileName) throws UnsupportedEncodingException {
        response.setContentType("application/vnd.openxmlformats-officedocument.spreadsheetml.sheet");
        response.setCharacterEncoding("utf-8");
        String fileName = URLEncoder.encode(rawFileName, "UTF-8").replaceAll("\\+", "%20");
        response.setHeader("Content-disposition", "attachment;filename*=utf-8''" + fileName + ".xlsx");
    }

    /**
     * 读取用户列表数据
     *
     * @return 用户列表数据
     * @throws IOException IO异常
     */
    private List<paymentVo> getPayment(Long actId) throws IOException {
        List<paymentVo> paymentVos = paymentMapper.queryAllPayments(actId);
        return paymentVos;

    }
}

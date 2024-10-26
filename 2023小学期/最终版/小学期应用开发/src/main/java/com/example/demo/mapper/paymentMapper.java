package com.example.demo.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.example.demo.Entity.payment;
import com.example.demo.Entity.vo.paymentVo;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.util.List;

@Mapper
public interface paymentMapper extends BaseMapper<payment> {
    List<paymentVo> queryAllPaymentData(@Param("actId") Long actId, @Param("userId") Long userId);

    List<paymentVo> queryAllPayments(@Param("actId") Long actId);
}

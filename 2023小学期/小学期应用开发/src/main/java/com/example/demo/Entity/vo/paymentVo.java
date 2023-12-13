package com.example.demo.Entity.vo;

import com.alibaba.excel.annotation.ExcelProperty;
import com.alibaba.excel.annotation.format.DateTimeFormat;
import com.example.demo.converter.payStateConverter;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.Date;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class paymentVo {
    /**
     * 用户名
     */
    @ExcelProperty(value = "姓名")
    private String name;
    @ExcelProperty(value = "手机号")
    private String phone;
    @ExcelProperty(value = "活动名")
    private String actName;
    @ExcelProperty(value = "支付费用")
    private Double price;
    @ExcelProperty(value = "支付状态",converter = payStateConverter.class)
    private int state;
    /**
     * 缴费说明
     */
    @ExcelProperty(value = "说明")
    private String notice;
    @ExcelProperty(value = "创建时间")
    @DateTimeFormat("yyyy-MM-dd HH:mm:ss")
    private Date createTime;
    @ExcelProperty(value = "支付时间")
    @DateTimeFormat("yyyy-MM-dd HH:mm:ss")
    private Date payTime;
}

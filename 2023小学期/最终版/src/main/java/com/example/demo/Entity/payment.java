package com.example.demo.Entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.*;

import java.util.Date;

@Builder
@Getter
@Setter
@TableName("payment")
public class payment {
    @TableId(value = "id",type = IdType.AUTO)
    private Long id;
    private Long userId;
    private Long actId;
    private Double price;
    private int state;
    private String notice;
    private Date createTime;
    private Date payTime;
}

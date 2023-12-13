package com.example.demo.Entity;

import com.baomidou.mybatisplus.annotation.*;
import com.example.demo.Handle.MyMetaObjectHandler;
import com.fasterxml.jackson.annotation.JsonFormat;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.Date;

@Data
@NoArgsConstructor
@AllArgsConstructor
@TableName("act_register")
public class actRegister {
    @TableId(value = "id",type = IdType.AUTO)
    private Long id;
    private Long userId;
    private Long actId;
    private Integer state;
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss", timezone = "GMT+8")
//    @TableField(value = "rTime",fill = FieldFill.INSERT)
    private Date rTime;
}

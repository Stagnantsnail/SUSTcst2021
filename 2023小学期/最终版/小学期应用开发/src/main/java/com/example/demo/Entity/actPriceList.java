package com.example.demo.Entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
@TableName("act_price_list")
public class actPriceList {
    @TableId(value = "id",type = IdType.AUTO)
    private Long id;
    private String name;
    private Double price;
    private String notice;
}

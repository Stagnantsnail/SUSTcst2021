package com.goos.Entity;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.ToString;


/**
 * id、商品名称、类别、产地、价格、生产日期、生产商等
 */

@Data
@AllArgsConstructor
@ToString
@NoArgsConstructor
public class Goods {
    private Long id;
    private String goodsName;
    private String type;
    private String createPlace;
    private Integer price;
    private String createTime;
    private String producer;

}

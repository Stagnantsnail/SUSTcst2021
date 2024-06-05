package com.goos.mapper;

import com.goos.Entity.Goods;
import org.apache.ibatis.annotations.Param;

import java.util.List;

public interface mapper {
    List query(@Param("type") String type, @Param("goodsName") String goodsName);
    int add(@Param("goods") Goods goods);
    int update(@Param("goods") Goods goods);
    int delete(@Param("id") Long id);

}

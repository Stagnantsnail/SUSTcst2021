package com.goos.Service;
import com.github.pagehelper.PageHelper;
import com.github.pagehelper.PageInfo;
import com.goos.Entity.Goods;
import com.goos.Utils.mybatisUtil;
import com.goos.mapper.mapper;
import org.apache.ibatis.session.SqlSession;
import org.springframework.stereotype.Service;
import java.sql.SQLException;
import java.util.HashMap;
import java.util.List;


@Service
public class GoodsServiceImpl implements GoodsService {

    public int add(Goods goods) {
        SqlSession sqlSession = mybatisUtil.getSqlSession("mybatisConfig.xml");
        mapper mapper = sqlSession.getMapper(mapper.class);
        return mapper.add(goods);

    }

    public int delete(Long id) {
        SqlSession sqlSession = mybatisUtil.getSqlSession("mybatisConfig.xml");
        mapper mapper = sqlSession.getMapper(mapper.class);
        return mapper.delete(id);
    }

    public int update(Goods goods) {

        SqlSession sqlSession = mybatisUtil.getSqlSession("mybatisConfig.xml");
        mapper mapper = sqlSession.getMapper(mapper.class);
        return mapper.update(goods);
    }

    public HashMap query(String type, int currentPage, int pageSize, String productsName) throws SQLException {
        SqlSession sqlSession = mybatisUtil.getSqlSession("mybatisConfig.xml");
        mapper mapper = sqlSession.getMapper(mapper.class);
        PageHelper.startPage(currentPage,pageSize);
        List data = mapper.query(type, productsName);
        PageInfo pageInfo = new PageInfo<>(data);
        HashMap hashMap = new HashMap<>();
        hashMap.put("list",data);
        hashMap.put("total",pageInfo.getTotal());
        return hashMap;

    }
}

//package com.goos.Dao;
//
//import com.goos.Entity.Goods;
//import org.springframework.beans.factory.annotation.Autowired;
//import org.springframework.jdbc.core.BeanPropertyRowMapper;
//import org.springframework.jdbc.core.JdbcTemplate;
//import org.springframework.stereotype.Repository;
//
//import java.sql.SQLException;
//import java.util.HashMap;
//import java.util.List;
//
//@Repository
//public class  GoodsOperation{
//    @Autowired
//    private JdbcTemplate jdbcTemplate;
//    public HashMap query(String type, int currentPage, int pageSize, String goodsName) throws SQLException{
//        String sql="";
//        List data;
//        Long total;
//        BeanPropertyRowMapper<Goods> goodsBeanPropertyRowMapper = new BeanPropertyRowMapper<Goods>(Goods.class);
//        if(type!=null &&goodsName!=null){
//           sql="select * from goodsinfo where type=? and goodsName=? order by id asc limit ?,?";
//            data= jdbcTemplate.query(sql, goodsBeanPropertyRowMapper, type, goodsName, (currentPage - 1) * pageSize, pageSize);
//        }else if(type!=null){
//            sql="select * from goodsinfo where type=?  order by id asc limit ?,?";
//            data= jdbcTemplate.query(sql,goodsBeanPropertyRowMapper,type,(currentPage - 1) * pageSize,pageSize);
//        }else if(goodsName!=null){
//            sql="select * from goodsinfo where  goodsName=? order by id asc limit ?,?";
//            data= jdbcTemplate.query(sql,goodsBeanPropertyRowMapper,goodsName,(currentPage - 1) * pageSize,pageSize);
//        }else {
//            sql="select * from goodsinfo order by id asc limit ?,?";
//            data= jdbcTemplate.query(sql,goodsBeanPropertyRowMapper,(currentPage - 1) * pageSize,pageSize);
//        }
//
//        if(type!=null && goodsName!=null) {
//
//            total = jdbcTemplate.queryForObject("select count(*) from goodsinfo where type= '" + type + "' and goodsname= '"+goodsName+"'",Long.class);
//        }else if(type!=null){
//
//            total = jdbcTemplate.queryForObject("select count(*) from goodsinfo where type= '" + type + "'",Long.class);//查询);
//        }else if(goodsName!=null){
//
//            total =jdbcTemplate.queryForObject("select count(*) from goodsinfo where goodsname= '"+goodsName+"'",Long.class);
//        }else {
//
//            total = jdbcTemplate.queryForObject("select count(*) from goodsinfo ",Long.class);
//        }
//        HashMap<String, Object> hashMap = new HashMap<String, Object>();
//        hashMap.put("list",data);
//        hashMap.put("total",total);
//        return hashMap;
//
//
//    }
//    public  int add(Goods goods){
//        String sql="insert into goodsinfo (goodsname,type,createplace,price,createtime,producer) values(?,?,?,?,?,?)";
//        return jdbcTemplate.update(sql, goods.getGoodsName(), goods.getType(), goods.getCreatePlace(), goods.getPrice(), goods.getCreateTime(), goods.getProducer());
//
//    }
//    public  int update(Goods goods){
//        String sql="update goodsinfo set goodsname=?,type=?,createplace=?,price=?,createtime=?,producer=? where id=?";
//        return jdbcTemplate.update(sql, goods.getGoodsName(), goods.getType(), goods.getCreatePlace(), goods.getPrice(), goods.getCreateTime(), goods.getProducer(),goods.getId());
//    }
//    public  int delete(Long id){
//        String sql="delete from goodsinfo where id=?";
//        return jdbcTemplate.update(sql,id);
//    }
//
//}

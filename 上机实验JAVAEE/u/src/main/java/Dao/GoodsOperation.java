package Dao;

import Entity.Goods;
import com.alibaba.fastjson.JSONObject;

import java.sql.*;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public class GoodsOperation {

    static Statement statement;
    static Connection connection;
    static {
        try {
            String url="jdbc:mysql://localhost:3306/goodsmanagersystem";
            String user="root";
            String password="13914782259tyz";
            Class.forName("com.mysql.cj.jdbc.Driver");//连接
             connection = DriverManager.getConnection(url, user, password);
             statement= connection.createStatement();//用来执行sql语句

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public static HashMap<String, Object> query(String type, int currentPage, int pageSize,String productsName) throws SQLException {
        ResultSet resultSet=null;
        ResultSet total=null;
        if(type!=null && productsName!=null) {
            resultSet= statement.executeQuery("select * from goodsinfo where type= '" + type + "' and goodsname= '"+productsName+"'" + "order by id asc limit " + (currentPage - 1) * pageSize + "," + pageSize);//查询

        }else if(type!=null){
            resultSet= statement.executeQuery("select * from goodsinfo where type= '" + type + "'" + "order by id asc limit " + (currentPage - 1) * pageSize + "," + pageSize);//查询

        }else if(productsName!=null){
            resultSet= statement.executeQuery("select * from goodsinfo where goodsname= '"+productsName+"'" + "order by id asc limit " + (currentPage - 1) * pageSize + "," + pageSize);//查询

        }else {
            resultSet= statement.executeQuery("select * from goodsinfo order by id asc limit " + (currentPage - 1) * pageSize + "," + pageSize);//查询

        }
        ArrayList<String> list = new ArrayList<String>();
        HashMap<String, Object> hashMap = new HashMap<String, Object>();

        while (resultSet.next()){
            Goods goods = new Goods((Long) resultSet.getObject(1),(String) resultSet.getObject(2),
                    (String) resultSet.getObject(3),(String) resultSet.getObject(4),
                    (Integer) resultSet.getObject(5),(String) resultSet.getObject(6),
                    (String) resultSet.getObject(7));
            list.add(JSONObject.toJSONString(goods));


        }
        if(type!=null && productsName!=null) {

            total = statement.executeQuery("select count(*) from goodsinfo where type= '" + type + "' and goodsname= '"+productsName+"'");
        }else if(type!=null){

            total = statement.executeQuery("select count(*) from goodsinfo where type= '" + type + "'");//查询);
        }else if(productsName!=null){

            total = statement.executeQuery("select count(*) from goodsinfo where goodsname= '"+productsName+"'");
        }else {

            total = statement.executeQuery("select count(*) from goodsinfo ");
        }

        total.next();
        hashMap.put("list",list);
        hashMap.put("total",(Long)total.getObject(1));
        return hashMap;
    }

    public static int add(Goods goods){
        try {
            String sql="insert into goodsinfo (goodsname,type,createplace,price,createtime,producer) values(?,?,?,?,?,?)";
            PreparedStatement preparedStatement = connection.prepareStatement(sql);
            preparedStatement.setString(1,goods.getGoodsName());
            preparedStatement.setString(2,goods.getType());
            preparedStatement.setString(3,goods.getCreatePlace());
            preparedStatement.setInt(4,goods.getPrice());
            preparedStatement.setString(5,goods.getCreateTime());
            preparedStatement.setString(6,goods.getProducer());
            int i = preparedStatement.executeUpdate();
            preparedStatement.close();
            return i;
        }catch (Exception e){
            e.printStackTrace();
        }
        return -1;

    }

    public static int update(Goods goods){
        String sql="update goodsinfo set goodsname=?,type=?,createplace=?,price=?,createtime=?,producer=? where id=?";
        try {
            PreparedStatement preparedStatement = connection.prepareStatement(sql);
            preparedStatement.setString(1,goods.getGoodsName());
            preparedStatement.setString(2,goods.getType());
            preparedStatement.setString(3,goods.getCreatePlace());
            preparedStatement.setInt(4,goods.getPrice());
            preparedStatement.setString(5,goods.getCreateTime());
            preparedStatement.setString(6,goods.getProducer());
            preparedStatement.setLong(7,goods.getId());
            int i = preparedStatement.executeUpdate();
            preparedStatement.close();
            return i;
        } catch (SQLException throwables) {
            throwables.printStackTrace();
        }
        return -1;
    }


    public static int delete(Long id){
        String sql="delete from goodsinfo where id=?";

        try {
            PreparedStatement preparedStatement = connection.prepareStatement(sql);
            preparedStatement.setLong(1,id);
            int i = preparedStatement.executeUpdate();
            preparedStatement.close();
            return i;
        } catch (SQLException throwables) {
            throwables.printStackTrace();
        }
        return -1;
    }

}

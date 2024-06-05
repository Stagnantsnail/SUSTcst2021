package Service;

import Dao.GoodsOperation;
import Entity.Goods;


import java.sql.SQLException;
import java.util.HashMap;
import java.util.List;

public class GoodsServiceImpl implements GoodsService {
    public int add(Goods goods) {
        return GoodsOperation.add(goods);
    }

    public int delete(Long id) {
        return GoodsOperation.delete(id);
    }

    public int update(Goods goods) {
        return  GoodsOperation.update(goods);
    }

    public HashMap<String, Object> query(String type, int currentPage, int pageSize,String productsName) throws SQLException {
        return GoodsOperation.query(type,currentPage,pageSize,productsName);
    }
}

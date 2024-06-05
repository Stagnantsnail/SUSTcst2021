package Service;

import Entity.Goods;

import java.sql.SQLException;
import java.util.HashMap;
import java.util.List;

public interface GoodsService {
    int add(Goods goods);
    int delete(Long id);
    int update(Goods goods);
    HashMap query(String type, int currentPage, int pageSize,String productsName) throws SQLException;
}

package cn.edu.usts.cs2018.service.base;

import java.io.Serializable;
import java.util.List;
import java.util.Map;

/**
 * @program: JavaWebApp
 * @description: Service基础接口
 * @author: Mr.Lu, DCE, USTS.
 * @create: 2020-03-07 15:53
 **/
public interface IBaseService <T, ID extends Serializable> {
    /**
     * @Description: 新增实体对象
     * @param entity 实体对象
     * @return 新增的实体对象数量
     */
    public int insert(T entity);

    /**
     * @Description: 更新实体对象
     * @param entity
     * @return 更新的实体对象数量
     */
    public int update(T entity);

    /**
     * @Description: 删除实体对象
     * @param id 实体对象id
     * @return 删除的实体对象数量
     */
    public int delete(ID id);

    /**
     * @Description: 查询所有结果集
     * @return: 对象集合的List
     */
    public List<T> findAll();

    /**
     * @Description: 通过id查询，返回唯一查询对象
     * @param id 对象的id
     * @return 对象T
     */
    public T findByID(ID id);

    /**
     * @Description: 保存或更新实体对象
     * @param entity 保存或更新实体对象
     * @return 成功true，失败false
     */
    public int  saveOrUpdate(T entity);

    /**
     * @Description: 根据条件查询实体数量
     * @param: strWhereCondition 查询条件子句
     * @return: 查询实体数量
     */
    public long count(String strWhereCondition);
}

package cn.edu.usts.cs2018.dao.base;

/**
 * @program: SpringMVC
 * @description: DAO基础类
 * @author: Mr.Lu, DCE, USTS.
 * @create: 2020-03-05 14:28
 **/

import java.io.Serializable;
import java.util.List;
import java.util.Map;

/**
 * 统一数据访问接口
 */
public interface IBaseDao<T, ID extends Serializable> {
    /**
     * @Description: 新增实体对象
     * @param: entity 实体对象
     * @return: 新增实体对象数量
     */
    public int  insert(T entity);

    /**
     * @Description: 新增实体对象
     * @param: List<T> 实体对象
     * @return: 新增实体对象数量
     */
    public int insert(List<T>  entityList);
    /**
     * @Description: 更新实体对象
     * @param: entity
     * @return: 更新实体对象数量
     */
    public int update(T entity);

    /**
     * @Description: 删除实体对象
     * @param: entity 实体对象ID
     * @return: 删除的实体对象数量
     */
    public int delete(ID id);

    /**
     * @Description: 通过id查询，返回唯一查询对象
     * @param: id 对象的id
     * @return: 对象T
     */
    public T findByID(ID id);

    /**
     * @Description: 保存或更新实体对象
     * @param: entity 实体对象
     * @return: 更新实体对象数量
     */
    public int saveOrUpdate(T entity);

    /**
     * @Description: 根据条件查询实体数量
     * @param: strWhereCondition 查询条件子句
     * @return: 查询实体数量
     */
    public long count(String strWhereCondition);

    /**
     * @Description: 查询所有结果集
     * @return: 对象集合的List
     */
    public List<T> findAll();

    /**
     * @Description: 根据条件查询，返回结果集(List)
     * @param: strWhere 查询条件子句
     * @param: params 条件子句的参数
     * @param: orderBy 排序方式参数(ASC/DESC)
     * @return: 对象集合的List
     */
    public List<T> find(String strWhere, Object[] params ,ORDERBY orderBy);

    /**
     * @Description: 调用存储过程，返回单结果集
     * @param: proceName 存储过程名称
     * @param: params 输入参数集合
     * @return: map对象结果集
     */
    public List<Map<String, Object>> callProcedure(String proceName, final List<Object> params);

}

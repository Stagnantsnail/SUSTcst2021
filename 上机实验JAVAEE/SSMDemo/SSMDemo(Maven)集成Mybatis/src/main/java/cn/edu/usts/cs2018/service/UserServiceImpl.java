package cn.edu.usts.cs2018.service;

import cn.edu.usts.cs2018.dao.base.IUserDao;
import cn.edu.usts.cs2018.entity.User;
import cn.edu.usts.cs2018.service.base.IUserService;
import cn.edu.usts.cs2018.utils.Pagination;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Service;

import javax.annotation.Resource;
import java.util.List;
import java.util.Map;

/**
 * @program: SpringMVC
 * @description: IUserService的实现类
 * @author: Mr.Lu, DCE, USTS.
 * @create: 2020-03-07 15:52
 **/
@Service(value="userService")
public class UserServiceImpl implements IUserService {
    @Autowired
    @Qualifier("userDao")
    private IUserDao dao;

    public void setDao(IUserDao dao) {
        this.dao = dao;
    }

    public UserServiceImpl(IUserDao dao) {
        this.dao = dao;
    }

    /**
     * @param user
     * @Description: 用户登录功能
     * @Param: 请求的用户User对象
     * @return: 存在返回指定的用户对象(封装其他信息)，失败返回null.
     */
    @Override
    public User login(User user) {
        return dao.login(user);
    }

    /**
     * @Description: 批量增加用户信息, 如数据从外部(文件)导入。
     */
    @Override
    public int insert(List<User> list) {
        return dao.insert(list);
    }

    /**
     * 新增实体对象
     */
    @Override
    public int insert(User entity) {
        return dao.insert(entity);
    }

    /**
     * 更新实体对象
     */
    @Override
    public int update(User entity) {
        return dao.update(entity);
    }

    /**
     * 删除实体对象
     */
    @Override
    public int delete(Integer id) {
        return dao.delete(id);
    }

    /**
     * @Description: 查询所有结果集
     * @return: 对象集合的List
     */
    @Override
    public List<User> findAll() {
        return dao.findAll();
    }

    /**
     * 通过id查询，返回唯一查询对象
     */
    @Override
    public User findByID(Integer id) {
        return dao.findByID(id);
    }

    /**
     * 保存或更新实体对象
     */
    @Override
    public int saveOrUpdate(User entity) {
        return dao.saveOrUpdate(entity);
    }

    /**
     * @param strWhereCondition
     * @Description: 根据条件查询实体数量
     * @param: strWhereCondition 查询条件子句
     * @return: 查询实体数量
     */
    @Override
    public long count(String strWhereCondition) {
        return dao.count(strWhereCondition);
    }

    /**
     * @description: 取得分页对象 Pagination
     * @param: [currentPage, rows] 当前页数（号），每页记录数
     * @return: cn.edu.usts.cs2018.utils.Pagination<cn.edu.usts.cs2018.entity.User>
     */
    @Override
    public Pagination<User> getPagination(int currentPage, int rows) {
        return dao.getPagination(currentPage, rows, 5);
    }
}

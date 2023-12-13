package cn.edu.usts.cs2018.dao.base;

import cn.edu.usts.cs2018.entity.User;
import cn.edu.usts.cs2018.utils.Pagination;

import java.util.List;

/**
 * @program: SpringMVC
 * @description: User类的Dao接口
 * @author: Mr.Lu, DCE, USTS.
 * @create: 2020-03-07 15:34
 **/
public interface IUserDao extends IBaseDao <User, Integer>{

    /**
    * @Description: 用户登录功能
    * @Param: 请求的用户User对象
    * @return:  存在返回指定的用户对象(封装其他信息)，失败返回null.
    */
    public User login(User user);

    /**
    * @Description: 查询指定用户。
    * @Param: 查询的用户名.
    * @return: 用户User对象.
    */
    public User findByName(String name);

    /**
     * @description: 分页功能
     * @param: [currentpage, rows, viewperpage] 当前页数、每页显示的记录数、可以显示多少页
     * @return: cn.edu.usts.cs2018.utils.Pagination
     */
    public Pagination getPagination(int currentpage, int rows, int viewperpage) ;
}

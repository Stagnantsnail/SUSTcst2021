package cn.edu.usts.cs2018.service.base;

import cn.edu.usts.cs2018.dao.base.IBaseDao;
import cn.edu.usts.cs2018.entity.User;
import cn.edu.usts.cs2018.utils.Pagination;

import java.util.List;

/**
 * @program: JavaWebApp
 * @description: User类的Service接口
 * @author: Mr.Lu, DCE, USTS.
 * @create: 2020-03-07 16:39
 **/
public interface IUserService extends IBaseService<User, Integer> {
    /**
     * @Description: 用户登录功能
     * @Param: 请求的用户User对象
     * @return:  存在返回指定的用户对象(封装其他信息)，失败返回null.
     */
    public User login(User user);

    /**
     * @Description: 批量增加用户信息,如数据从外部(文件)导入。
     * @Param: [list]增加的用户对象列表.
     * @return: 新增记录数.
     */
    public int insert(List<User> list);

    /**
    * @description: 取得分页对象 Pagination
    * @param: [currentPage, rows] 当前页数（号），每页记录数
    * @return: cn.edu.usts.cs2018.utils.Pagination<cn.edu.usts.cs2018.entity.User>
    */
    public Pagination<User>  getPagination(int currentPage, int rows) ;
}

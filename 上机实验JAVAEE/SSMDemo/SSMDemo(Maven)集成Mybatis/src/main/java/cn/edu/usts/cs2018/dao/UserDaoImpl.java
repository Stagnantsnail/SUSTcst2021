package cn.edu.usts.cs2018.dao;

import cn.edu.usts.cs2018.dao.base.IUserDao;
import cn.edu.usts.cs2018.dao.base.ORDERBY;
import cn.edu.usts.cs2018.entity.User;
import cn.edu.usts.cs2018.utils.Pagination;
import org.springframework.jdbc.core.BeanPropertyRowMapper;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.stereotype.Repository;

import javax.annotation.Resource;
import java.util.List;
import java.util.Map;

/**
 * @program: SpringMVC
 * @description: User类的Dao实现
 * @author: Mr.Lu, DCE, USTS.
 * @create: 2020-03-07 15:45
 **/
@Repository(value = "userDao")
public class UserDaoImpl implements IUserDao {
    // 声明JdbcTemplate属性及其setter方法
    @Resource(name="jdbcTemplate")
    private JdbcTemplate jdbcTemplate;

    public void setJdbcTemplate(JdbcTemplate jdbcTemplate) {
        this.jdbcTemplate = jdbcTemplate;
    }

    /**
    * Description: 构造方法
    */
    public UserDaoImpl() {
    }

     @Override
    public int insert(List<User> list) {
        int result = 0 ;

        for ( User user : list ) {
            if(insert(user) == 1) {
                result ++;
            }
        }

        return result;
    }

    @Override
    public int insert(User user) {
        int result = 0;
        String strSQL = "INSERT INTO users(username, realname, password, " +
                                                "telephone, address, birthday, department) " +
                                                "  values(?,?,?,?,?,?,?)";

        Object [] params = new Object[] {
                user.getUserName(),
                user.getRealName(),
                user.getPassword(),
                user.getTelphone(),
                user.getAddress(),
                user.getBirthday(),
                user.getDepartment()
        }   ;

        try {
            // 执行添加操作，返回的是受SQL语句影响的记录条数
            result = this.jdbcTemplate.update(strSQL, params);
        } catch (Exception e) {
            e.printStackTrace();
        }
        return result;
    }

    @Override
    public int delete(Integer id) {
        int result =0;
        String strSQL = "Delete From users Where id=?";
        try {
            result  = this.jdbcTemplate.update(strSQL, id);
        } catch (Exception e) {
            e.printStackTrace();
        }
        return 0;
    }

    /**
     * @Description: 更新实体对象
     * @param: user
     * @return: 更新实体对象数量
     */
    @Override
    public int update(User user) {
        return saveOrUpdate(user);
    }

    /**
     * @Description: 保存或更新实体对象
     * @param: user 实体对象
     * @return: 更新实体对象数量
     */
    @Override
    public int saveOrUpdate(User user) {
        int result=0;

        String strSQL = "UPDATE users SET username=?,realname=?,  telephone=?, " +
                "address=?, birthday=?, department=?    WHERE id=? ";
        Object [] params = new Object[] {
                user.getUserName(),
                user.getRealName(),
                user.getTelphone(),
                user.getAddress(),
                user.getBirthday(),
                user.getDepartment(),
                user.getId()
        }   ;

        try {
            // 执行update操作，返回的是受SQL语句影响的记录条数
            result = this.jdbcTemplate.update(strSQL, params);
        } catch (Exception e) {
            e.printStackTrace();
        }
        return result;
    }

    /**
     * @Description: 根据条件查询，返回结果集(List)
     * @param: params 条件子句的参数(默认排序方式=ASC)
     * @return: 对象集合的List
     */
    public List<User> find(String strWhere, Object[] params) {
        return find(strWhere,  params, ORDERBY.ASC) ;
    }

    /**
     * @Description: 查询所有结果集
     * @return: 对象集合的List
     */
    @Override
    public List<User> findAll() {
        return find("",null,ORDERBY.ASC);
    }

    /**
     * @Description: 通过id查询，返回唯一查询对象
     * @param: id 对象的id
     * @return: 对象User
     */
    @Override
    public User findByID(Integer id) {
        String strSQL = "SELECT * FROM users WHERE id=? ;";
        return findOneUser(strSQL, new Object [] {id });
    }

    /**
     * @Description: 通过name查询，返回唯一查询对象
     * @param: name 对象的name
     * @return: 对象User
     */
    @Override
    public User findByName(String name) {
        String strSQL = "SELECT * FROM users WHERE username=?  ";
        return findOneUser(strSQL, new Object [] {name});
    }

    /**
     * @Description: 根据条件查询，返回结果集(List)
     * @param: strWhere 查询条件子句
     * @param: params 条件子句的参数
     * @param: orderBy 排序方式参数(ASC/DESC)
     * @return: 对象集合的List
     */
    @Override
    public List<User> find(String strWhere, Object[] params, ORDERBY orderBy) {
        List<User>  list = null;
        String strOrderBy = (orderBy == ORDERBY.ASC) ? "ASC" : "DESC";

        String strSQL = "SELECT * FROM users " ;
        if(strWhere !=null)
            strSQL += strWhere + " ORDER BY  id "+ strOrderBy ;
        else
            strSQL += " ORDER BY id "+ strOrderBy ;
        try {
            // 创建一个新的BeanPropertyRowMapper对象
            RowMapper<User> rowMapper =
                    new BeanPropertyRowMapper<User>(User.class);
            // 执行静态的SQL查询，并通过RowMapper返回结果
            if(params!=null) {
                list = this.jdbcTemplate.query(strSQL, rowMapper, params);
            }
            else
                list =  this.jdbcTemplate.query(strSQL, rowMapper);
        } catch (Exception e) {
            e.printStackTrace();
        }
        return list;
    }
    /**
     * @Description: 用户登录功能
     * @Param: 请求的用户User对象
     * @return:  存在返回指定的用户对象(封装其他信息)，失败返回null.
     */
    @Override
    public User login(User user) {
        String strSQL = "SELECT * FROM users WHERE username=?  AND  password=? ;" ;
        Object [] params = {user.getUserName(), user.getPassword()};
        System.out.println(user);
        return findOneUser(strSQL, params);
    }

    /**
     *  @description: 具体查询操作，统一封装方法
     * @param strSQL
     * @param params 查询参数
     * @return　User
     */
    private User findOneUser(String strSQL, Object[] params) {
        User user = null;
        try {
            // 创建一个新的BeanPropertyRowMapper对象   类Class
            RowMapper<User> rowMapper =
                    new BeanPropertyRowMapper<User>(User.class);
            // 将params绑定到SQL语句中，并通过RowMapper返回一个Customer类型的单行记录
            user = this.jdbcTemplate.queryForObject(strSQL, rowMapper, params);
        }
        catch (Exception e)
        {
            //e.printStackTrace();
            System.out.println("查询客户:" + params[0] + "，操作失败。");
        }
        return user;
    }

    @Override
    public long count(String strWhere) {
        int total = 0;
        String strSQL = "SELECT COUNT(*) AS count FROM users " ;
        if(strWhere != null)
            strSQL += strWhere;

        try {
            total = this.jdbcTemplate.queryForObject(strSQL, Integer.class);
        }
        catch (Exception e)
        {
            e.printStackTrace();
        }
        return total;
    }


    @Override
    public List<Map<String, Object>> callProcedure(String proceName, List<Object> params) {
        return null;
    }

    /**
    * @description: 分页功能
    * @param: [currentpage, rows, viewperpage] 当前页数、每页显示的记录数、可以显示多少页
    * @return: cn.edu.usts.cs2018.utils.Pagination
    */
    @Override
    public Pagination getPagination(int currentpage , int  rows , int viewperpage) {

        String strSQL = "SELECT * FROM users  ORDER BY  id ASC LIMIT " +
                                                (currentpage - 1) * rows + "," + rows;
        List<User> list ;
        long totalrecordnumber = count(null);
        Pagination<User> pageView = null;
        try {
            // 创建一个新的BeanPropertyRowMapper对象
            RowMapper<User> rowMapper =
                    new BeanPropertyRowMapper<User>(User.class);
            // 执行静态的SQL查询，并通过RowMapper返回结果
            list = this.jdbcTemplate.query(strSQL, rowMapper);

            // 将数据封装到Pagination
            pageView = new Pagination<User>(list, totalrecordnumber,
                    currentpage, rows, viewperpage);
        }
        catch (Exception ex)
        {
            ex.printStackTrace();
        }
        return pageView;
    }

}

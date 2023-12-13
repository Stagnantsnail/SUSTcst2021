package cn.edu.usts.cs;

import static org.junit.Assert.assertTrue;

import cn.edu.usts.cs.po.Customer;
import cn.edu.usts.cs.po.User;
import cn.edu.usts.cs.utils.MybatisUtils;
import org.apache.ibatis.io.Resources;
import org.apache.ibatis.session.SqlSession;
import org.apache.ibatis.session.SqlSessionFactory;
import org.apache.ibatis.session.SqlSessionFactoryBuilder;
import org.junit.Test;

import java.io.InputStream;
import java.util.List;

/**
 * MyBatis之一
 *   入门程序测试类与
 * MyBatis之二
 * 　　　　MyBatis核心配置测试类
 */
public class AppTest 
{
    /**
     * Rigorous Test :-)
     */
    @Test
    public void shouldAnswerWithTrue()
    {
        assertTrue( true );
    }

    /**
     * 根据客户编号查询客户信息
     */
    @Test
    public void findCustomerByIdTest() throws Exception {
        // 1、读取配置文件
        String resource = "mybatis-config.xml";
        InputStream inputStream =
                Resources.getResourceAsStream(resource);
        // 2、根据配置文件构建SqlSessionFactory
        SqlSessionFactory sqlSessionFactory =
                new SqlSessionFactoryBuilder().build(inputStream);
        // 3、通过SqlSessionFactory创建SqlSession
        SqlSession sqlSession = sqlSessionFactory.openSession();
        // 4、SqlSession执行映射文件中定义的SQL，并返回映射结果
        Customer customer = sqlSession.selectOne("cn.edu.usts.cs.mapper"
                + ".CustomerMapper.findCustomerById", 101);
        // 打印输出结果
        System.out.println(customer.toString());
        // 5、关闭SqlSession
        sqlSession.close();
    }

    /**
     * 根据用户名称来模糊查询用户信息列表
     */
    @Test
    public void findCustomerByNameTest() throws Exception{
        // 1、读取配置文件
        String resource = "mybatis-config.xml";
        InputStream inputStream = Resources.getResourceAsStream(resource);
        // 2、根据配置文件构建SqlSessionFactory
        SqlSessionFactory sqlSessionFactory =
                new SqlSessionFactoryBuilder().build(inputStream);
        // 3、通过SqlSessionFactory创建SqlSession
        SqlSession sqlSession = sqlSessionFactory.openSession();
        // 4、SqlSession执行映射文件中定义的SQL，并返回映射结果
        List<Customer> customers = sqlSession.selectList("cn.edu.usts.cs.mapper"
                + ".CustomerMapper.findCustomerByName", "t");
        for (Customer customer : customers) {
            //打印输出结果集
            System.out.println(customer);
        }
        // 5、关闭SqlSession
        sqlSession.close();
    }

    /**
     * 添加客户
     */
    @Test
    public void addCustomerTest() throws Exception{
        // 1、读取配置文件
        String resource = "mybatis-config.xml";
        InputStream inputStream = Resources.getResourceAsStream(resource);
        // 2、根据配置文件构建SqlSessionFactory
        SqlSessionFactory sqlSessionFactory =
                new SqlSessionFactoryBuilder().build(inputStream);
        // 3、通过SqlSessionFactory创建SqlSession
        SqlSession sqlSession = sqlSessionFactory.openSession();
        // 4、SqlSession执行添加操作
        // 4.1创建Customer对象，并向对象中添加数据
        Customer customer = new Customer();
        customer.setUsername("rose");
        customer.setJobs("student");
        customer.setPhone("13333533092");
        // 4.2执行SqlSession的插入方法，返回的是SQL语句影响的行数
        int rows = sqlSession.insert("cn.edu.usts.cs.mapper"
                + ".CustomerMapper.addCustomer", customer);
        // 4.3通过返回结果判断插入操作是否执行成功

        // 4.4提交或回滚事务
        if(rows > 0){
            System.out.println("您成功插入了"+rows+"条数据！");
            sqlSession.commit();
        }else{
            System.out.println("执行插入操作失败！！！");
            sqlSession.rollback();
        }
        // 4.4提交事务
        sqlSession.commit();
        // 5、关闭SqlSession
        sqlSession.close();
    }

    /**
     * 更新客户
     */
    @Test
    public void updateCustomerTest() throws Exception{
        // 1、读取配置文件
        String resource = "mybatis-config.xml";
        InputStream inputStream = Resources.getResourceAsStream(resource);
        // 2、根据配置文件构建SqlSessionFactory
        SqlSessionFactory sqlSessionFactory =
                new SqlSessionFactoryBuilder().build(inputStream);
        // 3、通过SqlSessionFactory创建SqlSession
        SqlSession sqlSession = sqlSessionFactory.openSession();
        // 4、SqlSession执行更新操作
        // 4.1创建Customer对象，对对象中的数据进行模拟更新
        Customer customer = new Customer();
        customer.setId(106);
        customer.setUsername("rose");
        customer.setJobs("programmer");
        customer.setPhone("13311111112");
        // 4.2执行SqlSession的更新方法，返回的是SQL语句影响的行数
        int rows = sqlSession.update("cn.edu.usts.cs.mapper"
                + ".CustomerMapper.updateCustomer", customer);
        // 4.3通过返回结果判断更新操作是否执行成功

        // 4.4提交或回滚事务
        if(rows > 0){
            System.out.println("您成功修改了"+rows+"条数据！");
            sqlSession.commit();
        }else{
            System.out.println("执行修改操作失败！！！");
            sqlSession.rollback();
        }

        // 5、关闭SqlSession
        sqlSession.close();
    }

    /**
     * 删除客户
     */
    @Test
    public void deleteCustomerTest() throws Exception{
        // 1、读取配置文件
        String resource = "mybatis-config.xml";
        InputStream inputStream = Resources.getResourceAsStream(resource);
        // 2、根据配置文件构建SqlSessionFactory
        SqlSessionFactory sqlSessionFactory =
                new SqlSessionFactoryBuilder().build(inputStream);
        // 3、通过SqlSessionFactory创建SqlSession
        SqlSession sqlSession = sqlSessionFactory.openSession();
        // 4、SqlSession执行删除操作
        // 4.1执行SqlSession的删除方法，返回的是SQL语句影响的行数
        int rows = sqlSession.delete("cn.edu.usts.cs.mapper"
                + ".CustomerMapper.deleteCustomer", 106);
        // 4.2通过返回结果判断删除操作是否执行成功

        // 4.3提交或回滚事务
        if(rows > 0){
            System.out.println("您成功删除了"+rows+"条数据！");
            sqlSession.commit();
        }else{
            System.out.println("执行删除操作失败！！！");
            sqlSession.rollback();
        }

        // 5、关闭SqlSession
        sqlSession.close();
    }

    @Test
    public void findAllCustomerTest() throws Exception {
        // 获取SqlSession(步骤1-3封装到MybatisUtils类中)
        SqlSession sqlSession = MybatisUtils.getSession();

        // 1、读取配置文件
//        String resource = "mybatis-config.xml";
//        InputStream inputStream = Resources.getResourceAsStream(resource);
//        // 2、根据配置文件构建SqlSessionFactory
//        SqlSessionFactory sqlSessionFactory =
//                new SqlSessionFactoryBuilder().build(inputStream);
//        // 3、通过SqlSessionFactory创建SqlSession
//        SqlSession sqlSession = sqlSessionFactory.openSession();
//        // 4、SqlSession执行映射文件中定义的SQL，并返回映射结果
        List<Customer> list = sqlSession.selectList("cn.edu.usts.cs.mapper.CustomerMapper.findAllCustomer");

        for (Customer customer : list) {
            System.out.println(customer);
        }
        // 5、关闭SqlSession
        sqlSession.close();

    }
}

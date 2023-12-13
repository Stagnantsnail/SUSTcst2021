package cn.edu.usts.cs2018.test;

import cn.edu.usts.cs2018.dao.mapper.CustomerMapper;
import cn.edu.usts.cs2018.entity.Customer;
import org.apache.ibatis.io.Resources;
import org.apache.ibatis.session.SqlSession;
import org.apache.ibatis.session.SqlSessionFactory;
import org.apache.ibatis.session.SqlSessionFactoryBuilder;
import org.junit.Test;

import java.io.IOException;
import java.io.InputStream;
import java.io.Reader;
import java.util.List;

/**
 * @program: springmvcdemo
 * @description:
 * @author: Mr.Lu, DCE, USTS.
 * @create: 2020-05-17 17:18
 **/
public class CustomerMybatisMApperTest {

    @Test
    public void customerFindByIdTest(){
        //定义读取文件名
        String resources = "MyBatis-config.xml";

        //创建流
        Reader reader = null;

        try {
            //读取mybatis config.xml到reader对象中
            reader = Resources.getResourceAsReader(resources);
        }catch (IOException e){
            e.printStackTrace();
        }

        //初始化mybatis，创建SqlSessionFactory
        SqlSessionFactory sqlMapper = new SqlSessionFactoryBuilder().build(reader);

        //创建Session实例
        SqlSession session = sqlMapper.openSession();

        //传入参数，返回结果
        Customer customer = session.selectOne("getCustomerById",2);
        // 1.使用selectOne时必须确保返回的结果条数小于等于一条.

        System.out.println(customer.toString());

        //关闭session
        session.close();
    }

    public SqlSessionFactory getSqlSessionFactory()throws IOException{
        String resources = "MyBatis-config.xml";
        InputStream inputStream = Resources.getResourceAsStream(resources);
        return new SqlSessionFactoryBuilder().build(inputStream);
    }

    @Test
    public void test02() throws IOException{
        //获取sqlsessionFactory
        SqlSessionFactory sqlSessionFactory=  getSqlSessionFactory();
        //获取sqlsession对象
        SqlSession openSession = sqlSessionFactory.openSession();

        try {
            //获取接口的实现类对象
            CustomerMapper mapper = openSession.getMapper(CustomerMapper.class);
            Customer customer = mapper.getCustomerById(8);
            System.out.println(customer.toString());
        }finally {
            openSession.close();
        }
    }

    @Test
    public void testUpdate()throws IOException{
        SqlSessionFactory sqlSessionFactory = getSqlSessionFactory();
        SqlSession openSession = sqlSessionFactory.openSession();

        try {
            CustomerMapper mapper = openSession.getMapper(CustomerMapper.class);

            //修改
            Customer customer = new Customer(8,"Tim", "tim123456", 20, "8888666@qq.com");
            mapper.update(customer);

            openSession.commit();
        }finally {
            openSession.close();
        }
    }

    @Test
    public void testAdd()throws IOException{
        SqlSessionFactory sqlSessionFactory = getSqlSessionFactory();
        SqlSession openSession = sqlSessionFactory.openSession();

        try {
            CustomerMapper mapper = openSession.getMapper(CustomerMapper.class);

            //添加
            Customer customer = new Customer("STim", "hahhh", 21, "666@qq.com");
            mapper.add(customer);

            //删除
            //mapper.deleteById(4);

            openSession.commit();
        }finally {
            openSession.close();
        }
    }

    @Test
    public void testDelete()throws IOException{
        SqlSessionFactory sqlSessionFactory = getSqlSessionFactory();
        SqlSession openSession = sqlSessionFactory.openSession();

        try {
            CustomerMapper mapper = openSession.getMapper(CustomerMapper.class);
            //删除
            mapper.deleteById(10);
            openSession.commit();
        }finally {
            openSession.close();
        }
    }

    @Test
    public void testSelectAll()throws IOException{
        SqlSessionFactory sqlSessionFactory = getSqlSessionFactory();

        SqlSession openSession = sqlSessionFactory.openSession();
        try {
            CustomerMapper mapper = openSession.getMapper(CustomerMapper.class);
            List<Customer> list = mapper.selectAll();
            System.out.println(list);

        }finally {
            openSession.close();
        }
    }

    @Test
    public void testSelect()throws IOException{
        SqlSessionFactory sqlSessionFactory = getSqlSessionFactory();

        SqlSession openSession = sqlSessionFactory.openSession();
        try {
            CustomerMapper mapper = openSession.getMapper(CustomerMapper.class);
            List<Customer> list = mapper.select("22");
            System.out.println(list);

        }finally {
            openSession.close();
        }
    }
}

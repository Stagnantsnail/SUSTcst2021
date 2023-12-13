package cn.edu.usts.cs2018.dao;

import cn.edu.usts.cs2018.dao.example.CustomerDAO;
import cn.edu.usts.cs2018.dao.mapper.CustomerMapper;
import cn.edu.usts.cs2018.entity.Customer;
import org.apache.ibatis.session.SqlSession;
import org.apache.ibatis.session.SqlSessionFactory;
import org.mybatis.spring.support.SqlSessionDaoSupport;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Repository;

import java.util.List;


/**
 * @program: SpringMVC
 * @description: Customer类的Dao实现(用Mapper接口)
 * @author: Mr.Lu, DCE, USTS.
 * @create: 2020-03-07 15:45
 **/
@Repository(value = "customerDao3")
public class CustomerDaoImplMapper  implements CustomerDAO {
    @Autowired
    private SqlSessionFactory sqlSessionFactory;

    public void setSqlSessionFactory(SqlSessionFactory sqlSessionFactory) {
        this.sqlSessionFactory = sqlSessionFactory;
    }

    // 通过id查询客户
    public Customer findById(Integer id) {
        SqlSession openSession = sqlSessionFactory.openSession();
        return openSession.selectOne("getCustomerById",id);
    }

    @Override
    public int insert(Customer cust) {
        int result = 1;
        SqlSession openSession = sqlSessionFactory.openSession();

        try {
            CustomerMapper mapper = openSession.getMapper(CustomerMapper.class);
            //添加
            mapper.add(cust);
            openSession.commit();
        }
        catch(Exception ex ) {
            result = -1;
        }
        finally {
            openSession.close();
        }
        return result;
    }

    @Override
    public Customer selectByName(String custname) {
        return null;
    }

    @Override
    public Customer selectByNamePwd(String custname, String pwd) {
        return null;
    }

    @Override
    public List<Customer> selectAll() {
        return null;
    }

    @Override
    public int delete(Integer id) {
        return 0;
    }

    @Override
    public int update(Customer cust) {
        return 0;
    }
}

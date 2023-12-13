package cn.edu.usts.cs.dao;

import org.mybatis.spring.support.SqlSessionDaoSupport;
import org.springframework.stereotype.Repository;

import cn.edu.usts.cs.idao.ICustomerDao;
import cn.edu.usts.cs.model.Customer;

// DAO方式开发
@Repository("customerDao")
public class CustomerDaoImpl 
                      extends SqlSessionDaoSupport implements ICustomerDao {
	// 通过id查询客户
	@Override
	public Customer findCustomerById(Integer id) {
         	return getSqlSession().selectOne("cn.edu.usts.cs.model"
				      + ".CustomerMapper.findCustomerById", id);
	}
}

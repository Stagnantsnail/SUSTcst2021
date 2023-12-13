package cn.edu.usts.cs.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import cn.edu.usts.cs.iservice.ICustomerService;
import cn.edu.usts.cs.mapper.CustomerMapper;
import cn.edu.usts.cs.model.Customer;
import org.springframework.transaction.annotation.Transactional;

/**
 * 使用Mapper接口中的方法(开发方式)
 * 接口：			CustomerMapper.java
 * Mapper映射：	CustomerMapper.xml
 */

@Service("customerService")
@Transactional  //开启事务
public class CustomerService implements ICustomerService {
	//注解注入CustomerMapper
	@Autowired
	private CustomerMapper customerMapper;
//	private CustomerMapper customerDao;
	
	//添加客户,使用Mapper接口中的方法
	@Override
	public void addCustomer(Customer customer) {
		this.customerMapper.addCustomer(customer);
		int i=1/0; //模拟添加操作后系统突然出现的异常问题,如果开启事务(加入@Transactional注解)，则放弃当前操作。
	}
	
	// 查找客户,使用Mapper接口中的方法(开发方式)
	@Override
	public Customer findCustomerById(Integer id) {
		Customer customer = this.customerMapper.findCustomerById(id);
	
		return customer;
	}
}

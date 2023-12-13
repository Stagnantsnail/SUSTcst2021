package cn.edu.usts.cs2018.service;

import java.util.List;

import cn.edu.usts.cs2018.entity.Customer;
import cn.edu.usts.cs2018.exception.RegisterException;

public interface CustomerService {
	public Customer login(String custname, String pwd);
	public int register(Customer cust)throws RegisterException;	// 增加(增)
	public Customer viewPersonal(String custname);
	public List<Customer> viewAll();

	public int delete(Integer id);	//删除(删)
	public int update(Customer cust);	//修改(改)
	public Customer findById(Integer id);
}

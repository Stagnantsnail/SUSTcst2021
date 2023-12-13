package cn.edu.usts.cs2018.dao.example;

import java.util.List;

import cn.edu.usts.cs2018.entity.Customer;

public interface CustomerDAO {
	public int insert(Customer cust); // 增加(增)
	public Customer selectByName(String custname);
	public Customer selectByNamePwd(String custname, String pwd);
	public List<Customer> selectAll();
	public int delete(Integer id);	//删除(删)
	public int update(Customer cust);	//修改(改)
	public Customer findById(Integer id);
}

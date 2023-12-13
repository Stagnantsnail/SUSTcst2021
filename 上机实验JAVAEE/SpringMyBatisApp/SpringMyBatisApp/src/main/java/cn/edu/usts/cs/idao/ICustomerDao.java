package cn.edu.usts.cs.idao;

import cn.edu.usts.cs.model.Customer;

public interface ICustomerDao {
	// 通过id查询客户
	public Customer findCustomerById(Integer id);
}

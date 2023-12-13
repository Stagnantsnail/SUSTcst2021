package cn.edu.usts.cs.mapper;

import cn.edu.usts.cs.model.Customer;
import org.springframework.stereotype.Repository;

// Mapper接口开发方式
@Repository			//表示这是一个dao层，如果没有这个注解，则采用MapperScannerConfigurer方式的配置中指定注解扫描则出错。
public interface CustomerMapper {
	// 通过id查询客户
	public Customer findCustomerById(Integer id);
	
	// 添加客户
	public void addCustomer(Customer customer);

}

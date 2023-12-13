package cn.edu.usts.cs2018.service;

import cn.edu.usts.cs2018.dao.CustomerDaoImplMapper;
import cn.edu.usts.cs2018.dao.example.CustomerDAO;
import cn.edu.usts.cs2018.dao.mapper.CustomerMapper;
import cn.edu.usts.cs2018.entity.Customer;
import cn.edu.usts.cs2018.exception.RegisterException;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import javax.annotation.Resource;
import java.util.List;

@Service(value = "customerServiceMapper")
//@Transactional
public class CustomerServiceImplforMapper  implements  CustomerService{
		@Autowired
		private CustomerMapper dao;
		
		public void setDao(CustomerMapper dao) {
			this.dao = dao;
		}

		public Customer findById(Integer id) {
			return dao.getCustomerById(id);
		}

		//添加客户
		public int register(Customer cust)throws RegisterException	// 增加(增)
		{
			int result =1;
			try {
				dao.add(cust);
			}
			catch (Exception ex) {
				result =0;
			}

			int i=1/0; //模拟添加操作后系统突然出现的异常问题,如果开启事务，则放弃当前操作。
			return result;
		}

		public Customer login(String custname,String pwd){
			System.out.println("invoke login...");
			Customer cust=dao.selectByNamePwd(custname, pwd);
			return cust ;
		}

	@Override
	public Customer viewPersonal(String custname) {
		return null;
	}

	@Override
	public List<Customer> viewAll() {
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



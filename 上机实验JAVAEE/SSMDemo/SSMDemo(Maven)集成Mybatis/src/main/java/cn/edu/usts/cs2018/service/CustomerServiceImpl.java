package cn.edu.usts.cs2018.service;

import java.util.List;

import cn.edu.usts.cs2018.dao.example.CustomerDAO;
import cn.edu.usts.cs2018.entity.Customer;
import cn.edu.usts.cs2018.exception.RegisterException;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Service;

@Service(value = "customerService")
public class CustomerServiceImpl implements CustomerService {
		@Autowired
		@Qualifier("customerDaoJdbcTemplate")
//		@Qualifier("customerDao")
//		@Resource(name="customerDaoJdbcTemplate")
		private CustomerDAO dao;
		
		public void setDao(CustomerDAO dao) {
			this.dao = dao;
		}

		public Customer login(String custname,String pwd){
			System.out.println("invoke login...");
			Customer cust=dao.selectByNamePwd(custname, pwd);
			return cust;
		}

		// 注册失败－－客户已存在
		public int register(Customer cust) throws RegisterException {
			int result = 0;
			System.out.println("invoke register...");

			Customer c = dao.selectByName(cust.getCustname());
			if (c == null) {
				dao.insert(cust);
			}
			else
			{
				throw new RegisterException("客户已经存在，请检查原始数据！注册用户失败.");
			}
			return result;
		}
		
		public Customer viewPersonal(String custname){
			System.out.println("invoke viewPersonal...");
			return dao.selectByName(custname);
		}
		
		public List<Customer> viewAll(){
			System.out.println("invoke viewAll...");
			return dao.selectAll();
		}

	@Override
	public int delete(Integer id) {
		return dao.delete(id);
	}

	@Override
	public int update(Customer cust) {
		return dao.update(cust);
	}

	public Customer findById(Integer id) {
		return dao.findById(id);
	}
}



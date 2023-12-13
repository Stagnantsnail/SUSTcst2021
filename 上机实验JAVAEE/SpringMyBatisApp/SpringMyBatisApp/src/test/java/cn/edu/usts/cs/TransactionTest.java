package cn.edu.usts.cs;

import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

import cn.edu.usts.cs.iservice.ICustomerService;
import cn.edu.usts.cs.model.Customer;
/**
 * 测试事务
 *    1)开启事务注解(applicationContext.xml);
 *    2)CustomerService.java;
 *    	@Service("customerService")
 * 		@Transactional
 */
public class TransactionTest {
	public static void main(String[] args) {
		ApplicationContext act = 
             new ClassPathXmlApplicationContext("applicationContext.xml");
		
		ICustomerService customerService = 
                                            act.getBean(ICustomerService.class);
		
		Customer customer = new Customer();
		customer.setUsername("zhangsan_YES??");
		customer.setJobs("Manager");
		customer.setPhone("13233330000");
		customerService.addCustomer(customer);
	}
}

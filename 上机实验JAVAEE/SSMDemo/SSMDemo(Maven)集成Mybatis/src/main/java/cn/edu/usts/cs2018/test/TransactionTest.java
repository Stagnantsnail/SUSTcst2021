package cn.edu.usts.cs2018.test;

import cn.edu.usts.cs2018.entity.Customer;
import cn.edu.usts.cs2018.service.CustomerService;
import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

import java.sql.SQLOutput;

/**
 * 测试事务
 */
public class TransactionTest {
	public static void main(String[] args) {
		ApplicationContext act = 
             new ClassPathXmlApplicationContext("applicationContext.xml");

		// 方法1　根据容器中Bean的id来获取指定的Bean
		CustomerService customerService = (CustomerService)
				act.getBean("customerServiceMapper");
//		CustomerService customerService = (CustomerService)
//				act.getBean("customerServiceMapper");
		Customer customer = new Customer();
		customer.setCustname("王四");
		customer.setAge(22);
		customer.setAddress("中华南路232号");
		try {
			customerService.register(customer);
		}
		catch(Exception ex) {
			System.out.println(ex.toString());
		}
		int i = 1/0;
	}
}

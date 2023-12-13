package cn.edu.usts.cs2018.test;

import cn.edu.usts.cs2018.dao.mapper.CustomerMapper;
import cn.edu.usts.cs2018.entity.Customer;
import cn.edu.usts.cs2018.service.CustomerService;
import org.junit.Test;
import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

/**
 * 由Mapper接口实现的DAO类测试
 */
public class MyBatisDaoAndServiceTest {

	// Dao测试，用Mapper接口
	@Test
	public void findCustomerByIdMapperTest(){	
	    ApplicationContext act = 
	            new ClassPathXmlApplicationContext("applicationContext.xml");
	    CustomerMapper customerMapper = act.getBean(CustomerMapper.class);
	    Customer customer = customerMapper.getCustomerById(2);
	    System.out.println(customer);
	}

	// Service测试
	@Test
	public void findByIdServiceTest(){
		ApplicationContext act =
				new ClassPathXmlApplicationContext("applicationContext.xml");
		// 方法1　根据容器中Bean的id来获取指定的Bean
		CustomerService customerService = (CustomerService)
				act.getBean("customerServiceMapper");
		// 方法2　由容器中创建指定的Bean
		//	CustomerService customerService = (CustomerService)
		//				act.getBean("customerServiceMapper");
		Customer customer = customerService.findById(12);
		System.out.println(customer);
	}

}

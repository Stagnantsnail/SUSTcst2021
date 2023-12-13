package cn.edu.usts.cs;

import org.junit.jupiter.api.Test;
import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

import cn.edu.usts.cs.idao.ICustomerDao;
import cn.edu.usts.cs.iservice.ICustomerService;
import cn.edu.usts.cs.mapper.CustomerMapper;
import cn.edu.usts.cs.model.Customer;
/**
 * Spring+MyBatis示例
 *
 * DAO测试类
 * mybatis-config.xml:
 *    <mappers>
 *          <mapper resource="cn/edu/usts/cs/model/CustomerMapper.xml" />
 *    </mappers>
 * 相关文件：  (1)cn.edu.usts.cs.* ; (2)applicationContext.xml
 *
 */
public class CustomerDaoTest {

	// 使用DAO方式，配置见<!--实例化Dao -->
	@Test
	public void findCustomerByIdDaoTest(){
		ApplicationContext act = 
		    new ClassPathXmlApplicationContext("applicationContext.xml");
		// 根据容器中Bean的id来获取指定的Bean
		//方法1
		ICustomerDao customerDao =
		             (ICustomerDao) act.getBean("customerDao");
		// 方法2
		//CustomerDaoImpl customerDao = act.getBean(CustomerDaoImpl.class);

		Customer customer = customerDao.findCustomerById(2);
		System.out.println(customer);
	}

//	通过Service调用
	@Test
	public void findCustomerByIdTest(){
		ApplicationContext act = 
		    new ClassPathXmlApplicationContext("applicationContext.xml");
          // 根据容器中Bean的id来获取指定的Service  Bean
//	     ICustomerService customerService = (ICustomerService)
//                 act.getBean("customerService");
		ICustomerService customerService = 
                act.getBean(ICustomerService.class);
		
		 Customer customer = customerService.findCustomerById(1);
		 System.out.println(customer);
	}

	// 使用CustomerMapper接口，配置见<!-- Mapper代理开发-->
	@Test
	public void findCustomerByIdMapperTest(){	
	    ApplicationContext act = 
	            new ClassPathXmlApplicationContext("applicationContext.xml");
	    CustomerMapper customerMapper = act.getBean(CustomerMapper.class);   
	    Customer customer = customerMapper.findCustomerById(1);
	    System.out.println(customer);
	}

}

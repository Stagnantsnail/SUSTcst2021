package test.cn.edu.usts.cs2018.dao; 

import cn.edu.usts.cs2018.dao.UserDaoImpl;
import cn.edu.usts.cs2018.dao.base.IUserDao;
import cn.edu.usts.cs2018.dao.base.ORDERBY;
import cn.edu.usts.cs2018.entity.User;

import org.junit.After;
import org.junit.Before;
import org.junit.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.junit.runner.RunWith;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.test.context.ContextConfiguration;
import org.springframework.test.context.junit.jupiter.SpringExtension;
import org.springframework.test.context.junit4.SpringJUnit4ClassRunner;

import javax.annotation.Resource;

import java.util.ArrayList;
import java.util.Date;
import java.util.List;

import static org.junit.Assert.assertEquals;

/** 
* UserDaoImpl Tester. 
* 
* @author <Authors name> 
* @since <pre>04/17/2020</pre> 
* @version 1.0 
*/
// 注解：Junit4
@RunWith(SpringJUnit4ClassRunner.class)
//@ExtendWith(SpringExtension.class)
@ContextConfiguration("classpath:applicationContext.xml")
//在junit5中，使用的是@ExtendWith(SpringExtension.class)来设置运行器。
// 且Java运行版本在jdk8或者更高。
// 导入的包是import org.junit.jupiter.api.Test; 测试方法不能用private.
public class UserDaoImplTest {

    @Autowired
	@Qualifier("userDao")
//    @Resource(name="useruserDao")
    private UserDaoImpl dao;

@Before
public void before() throws Exception {
//    ApplicationContext ctx = new ClassPathXmlApplicationContext(
//            "applicationContext.xml");
//    dao = (UserDaoImpl) ctx.getBean("userDao");
} 

@After
public void after() throws Exception { 
} 

/** 
* 
* Method: setJdbcTemplate(JdbcTemplate jdbcTemplate) 
* 
*/ 
@Test
public void testSetJdbcTemplate() throws Exception { 
//TODO: Test goes here... 
} 

/** 
* 
* Method: insert(List<User> list) 
* 
*/ 
@Test
public void testInsertList() throws Exception { 
//TODO: Test goes here...
    List<User> list = new ArrayList<User>();
    list.add(new User("cc","cc123"));
    list.add(new User("dd","dd123"));
    assertEquals("Error",2,dao.insert(list) );
} 

/** 
* 
* Method: insert(User user) 
* 
*/ 
@Test
public void testInsertUser() throws Exception { 
//TODO: Test goes here...
    User user = new User("cc","cc123");
    assertEquals("Error",1,dao.insert(user) );
    // 断言
} 

/** 
* 
* Method: delete(Integer id) 
* 
*/ 
@Test
public void testDelete() throws Exception { 
//TODO: Test goes here...
    System.out.println(dao.findByID(1374));
    dao.delete(1374);
    System.out.println(dao.findByID(1374));
} 

/** 
* 
* Method: update(User user) 
* 
*/ 
@Test
public void testUpdate() throws Exception { 
//TODO: Test goes here...
    User user = new User(7375,"davi","davi","davi998","3450987", "RD",new Date(),"SS");
    assertEquals("Error", 1 ,dao.update(user));
} 

/** 
* 
* Method: saveOrUpdate(User user) 
* 
*/ 
@Test
public void testSaveOrUpdate() throws Exception { 
//TODO: Test goes here... 
} 

/** 
* 
* Method: find(String strWhere, Object[] params) 
* 
*/ 
@Test
public void testFindForStrWhereParams() throws Exception { 
//TODO: Test goes here...
    System.out.println(
            dao.find("WHERE username=?", new Object[]{"cc"})
    );
} 

/** 
* 
* Method: findAll() 
* 
*/ 
@Test
public void testFindAll() throws Exception { 
//TODO: Test goes here...
    System.out.println(dao.findAll());
} 

/** 
* 
* Method: findByID(Integer id) 
* 
*/ 
@Test
public void testFindByID() throws Exception { 
//TODO: Test goes here...
    assertEquals("Error",null,
            dao.findByID(1002));
} 

/** 
* 
* Method: findByName(String name) 
* 
*/ 
@Test
public void testFindByName() throws Exception { 
//TODO: Test goes here...
    assertEquals("Error",null,
            dao.findByName("tom"));
} 

/** 
* 
* Method: find(String strWhere, Object[] params, ORDERBY orderBy) 
* 
*/ 
@Test
public void testFindForStrWhereParamsOrderBy() throws Exception { 
//TODO: Test goes here...
    System.out.println(
            dao.find("WHERE username=?", new Object[]{"cc"}, ORDERBY.DESC)
    );
} 

/** 
* 
* Method: login(User user) 
* 
*/ 
@Test
public void testLogin() throws Exception { 
//TODO: Test goes here...
    assertEquals("Error",null,
                dao.login(new User("tom","tom987")));
    assertEquals("Error",null,
            dao.login(new User("davi","davi33")));

    User u = dao.login(new User("tom","tom987"));
    System.out.println(u);
} 

/** 
* 
* Method: count(String strWhere) 
* 
*/ 
@Test
public void testCount() throws Exception { 
//TODO: Test goes here...
    System.out.println("TestCount()");
    System.out.println(dao.count(" WHERE username='cc'"));
} 

/** 
* 
* Method: callProcedure(String proceName, List<Object> params) 
* 
*/ 
@Test
public void testCallProcedure() throws Exception { 
//TODO: Test goes here... 
} 

/** 
* 
* Method: getPagination(int currentpage, int  rows, int viewperpage) 
* 
*/ 
@Test
public void testGetPagination() throws Exception { 
//TODO: Test goes here... 
} 


/** 
* 
* Method: findOneUser(String strSQL, Object[] params) 
* 
*/ 
@Test
public void testFindOneUser() throws Exception { 
//TODO: Test goes here... 
/* 
try { 
   Method method = UserDaoImpl.getClass().getMethod("findOneUser", String.class, Object[].class); 
   method.setAccessible(true); 
   method.invoke(<Object>, <Parameters>); 
} catch(NoSuchMethodException e) { 
} catch(IllegalAccessException e) { 
} catch(InvocationTargetException e) { 
} 
*/
} 

} 

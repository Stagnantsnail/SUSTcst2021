package cn.edu.usts.cs2018.dao.example;

import cn.edu.usts.cs2018.entity.Customer;
import org.springframework.jdbc.core.BeanPropertyRowMapper;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.stereotype.Repository;

import javax.annotation.Resource;
import java.util.ArrayList;
import java.util.List;

@Repository(value = "customerDaoJdbcTemplate")  //	customerDAOImpl
public class CustomerDAOJdbcTemplateImpl implements CustomerDAO {

	@Resource(name="jdbcTemplate")
	private JdbcTemplate jdbcTemplate;// 声明JdbcTemplate属性及其setter方法

	public void setJdbcTemplate(JdbcTemplate jdbcTemplate) {
		this.jdbcTemplate = jdbcTemplate;
	}

	@Override
	public int insert(Customer cust) {
		int result = 0;
		String sql="insert into customer(custname, pwd, age, address) values(?,?,?,?)";
		// 定义数组来存放SQL语句中的参数
		Object[] params = new Object[]{
				cust.getCustname(),
				cust.getPwd(),
				cust.getAge(),
				cust.getAddress()
		};
		try {
			// 执行添加操作，返回的是受SQL语句影响的记录条数
			result = this.jdbcTemplate.update(sql, params);
		} catch (Exception e) {
			e.printStackTrace();
		}
		return result;
	}

	@Override
	public Customer selectByName(String custname) {
		String strSQL = "SELECT * FROM customer WHERE custname=?  ";
		return getCustomer(strSQL, new Object [] {custname});
	}

	@Override
	public Customer selectByNamePwd(String custname, String pwd) {
		String strSQL = "SELECT * FROM customer WHERE custname=?  AND pwd=?";
		Object []params = {
								custname,
								pwd
		};
		return getCustomer(strSQL, params);
	}

	@Override
	public List<Customer> selectAll() {
		List<Customer> list=new ArrayList<Customer>();
		// 定义SQL语句
		String sql = "Select * From customer";
		try {
			// 创建一个新的BeanPropertyRowMapper对象
			RowMapper<Customer> rowMapper =
					new BeanPropertyRowMapper<Customer>(Customer.class);
			// 执行静态的SQL查询，并通过RowMapper返回结果
			list =  this.jdbcTemplate.query(sql, rowMapper);
		} catch (Exception e) {
			e.printStackTrace();
		}
		return list;
	}

	@Override
	public int delete(Integer id) {
		int result =0;
		String sql = "Delete From customer Where id=?";
		try {
			result  = this.jdbcTemplate.update(sql, id);
		} catch (Exception e) {
			e.printStackTrace();
		}
		return result;
	}

	@Override
	public int update(Customer cust) {
		int result = 0 ;
		String sql = "Update customer Set custname=?,pwd=?,age=?,address=?  Where id=?";
		// 定义数组来存放SQL语句中的参数
		Object[] params = new Object[] {
				cust.getCustname(),
				cust.getPwd(),
				cust.getAge(),
				cust.getAddress(),
				cust.getId()
		};
		try {
			// 执行添加操作，返回的是受SQL语句影响的记录条数
			result = this.jdbcTemplate.update(sql, params);
		} catch (Exception e) {
			e.printStackTrace();
		}
		return result;
	}

	@Override
	public Customer findById(Integer id) {
		String strSQL = "SELECT * FROM customer WHERE id=?  ";
		return getCustomer(strSQL,new Object [] {id });
	}

	/**
	 *   具体查询操作，统一封装方法
	 * @param strSQL
	 * @param params
	 * @return　Customer
	 */
	private Customer getCustomer(String strSQL, Object[] params) {
		Customer customer = null;
		try {
			// 创建一个新的BeanPropertyRowMapper对象   类Class
			RowMapper<Customer> rowMapper =
					new BeanPropertyRowMapper<Customer>(Customer.class);
			// 将params绑定到SQL语句中，并通过RowMapper返回一个Customer类型的单行记录
			customer = this.jdbcTemplate.queryForObject(strSQL, rowMapper, params);
		}
		catch (Exception e)
		{
			System.out.println("查询客户:" + params[0] + "，操作失败。");
		}
		return customer;
	}
}

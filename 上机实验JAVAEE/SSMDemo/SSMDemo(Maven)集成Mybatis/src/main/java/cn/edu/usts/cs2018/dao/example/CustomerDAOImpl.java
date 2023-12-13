package cn.edu.usts.cs2018.dao.example;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;

import javax.sql.DataSource;

import cn.edu.usts.cs2018.entity.Customer;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Repository;

@Repository(value = "customerDao0")  //	customerDAOImpl
public class CustomerDAOImpl implements CustomerDAO {
	@Autowired
	@Qualifier("dataSource")		// 指定注入Bean
	private DataSource dataSource;

	//连接池－－WEB环境，并发10000－－＞JDBC－－＞10000连接－－＞数据库连接池
	public void setDataSource(DataSource dataSource) {
		this.dataSource = dataSource;
	}

	public List<Customer> selectAll(){
		List<Customer> list=new ArrayList<Customer>();
		Connection conn=null;

		try {
			conn=dataSource.getConnection();
			Statement stmt=conn.createStatement();
			String sql="select custname,age,address from customer";
			ResultSet rs=stmt.executeQuery(sql);
			while(rs.next()){
				list.add(new Customer(rs.getString(1),
								null,rs.getInt(2),
								rs.getString(3)));
			}
			
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}finally{
			if(conn!=null){
				try {
					conn.close();
				} catch (SQLException e) {
					// TODO Auto-generated catch block
					e.printStackTrace();
				}
			}
		}
		
		return list;
	}
	
	public Customer selectByName(String custname){
		Customer cust=null;
		Connection conn=null;
		String sql="select * from customer where custname=?";
		try {
			conn=dataSource.getConnection();
			PreparedStatement pstmt=conn.prepareStatement(sql);
			pstmt.setString(1, custname);
			ResultSet rs=pstmt.executeQuery();
			if(rs.next()){
				cust=new Customer(rs.getString(1),rs.getString(2),rs.getInt(3),rs.getString(4));
			}
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}finally{
			if(conn!=null){
				try {
					conn.close();
				} catch (SQLException e) {
					// TODO Auto-generated catch block
					e.printStackTrace();
				}
			}
		}
		return cust;
	}
	
	public Customer selectByNamePwd(String custname,String pwd){
		Customer cust=null;
		Connection conn=null;
		String sql="select * from customer where custname=? and pwd=?";
		try {
			conn=dataSource.getConnection();
			PreparedStatement pstmt=conn.prepareStatement(sql);
			pstmt.setString(1, custname);
			pstmt.setString(2, pwd);
			ResultSet rs=pstmt.executeQuery();
			if(rs.next()){
				cust=new Customer(rs.getInt("id"),
						rs.getString("custname"),rs.getString("pwd"),
						rs.getInt("age"),rs.getString("address"));
			}
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}finally{
			if(conn!=null){
				try {
					conn.close();
				} catch (SQLException e) {
					// TODO Auto-generated catch block
					e.printStackTrace();
				}
			}
		}
		return cust;
	}
	
	public int  insert(Customer cust){
		int result = 0;
		Connection conn=null;
		String sql="insert into customer(custname, pwd, age, address) values(?,?,?,?)";
		try {
			conn=dataSource.getConnection();
			PreparedStatement pstmt=conn.prepareStatement(sql);
			pstmt.setString(1, cust.getCustname());
			pstmt.setString(2, cust.getPwd());
			pstmt.setInt(3, cust.getAge());
			pstmt.setString(4, cust.getAddress());
			result = pstmt.executeUpdate();
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}finally{
			if(conn!=null){
				try {
					conn.close();
				} catch (SQLException e) {
					// TODO Auto-generated catch block
					e.printStackTrace();
				}
			}
		}
		return  result;
	}

	@Override
	public int delete(Integer id) {
		return 0;
	}

	@Override
	public int update(Customer cust) {
		return 0;
	}

	@Override
	public Customer findById(Integer id) {
		return null;
	}
}

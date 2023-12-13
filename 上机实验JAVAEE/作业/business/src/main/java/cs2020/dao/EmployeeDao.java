package cs2020.dao;

import cs2020.entity.Employee;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class EmployeeDao {

    /**
     * 添加员工信息
     *
     * @param conn     数据库连接
     * @param employee 员工信息
     * @throws SQLException
     */
    public static void add(Connection conn, Employee employee) throws SQLException {
        String sql = "insert into employee(name, gender, birthday, department_id) values(?, ?, ?, ?)";
        PreparedStatement pstmt = conn.prepareStatement(sql);
        pstmt.setString(1, employee.getName());
        pstmt.setString(2, employee.getGender());
        pstmt.setString(3, employee.getBirthday());
        pstmt.setInt(4, employee.getDepartment_id());
        pstmt.executeUpdate();
    }

    /**
     * 根据员工编号删除员工信息
     *
     * @param conn        数据库连接
     * @param employee_id 员工编号
     * @throws SQLException
     */
    public static void delete(Connection conn, int employee_id) throws SQLException {
        String sql = "delete from employee where employee_id = ?";
        PreparedStatement pstmt = conn.prepareStatement(sql);
        pstmt.setInt(1, employee_id);
        pstmt.executeUpdate();
    }

    /**
     * 更新员工信息
     *
     * @param conn     数据库连接
     * @param employee 员工信息
     * @throws SQLException
     */
    public static void update(Connection conn, Employee employee) throws SQLException {
        String sql = "update employee set name = ?, gender = ?, birthday = ?, department_id = ? where employee_id = ?";
        PreparedStatement pstmt = conn.prepareStatement(sql);
        pstmt.setString(1, employee.getName());
        pstmt.setString(2, employee.getGender());
        pstmt.setString(3, employee.getBirthday());
        pstmt.setInt(4, employee.getDepartment_id());
        pstmt.setInt(5, employee.getEmployee_id());
        pstmt.executeUpdate();
    }

    /**
     * 根据员工编号查询员工信息
     *
     * @param conn        数据库连接
     * @param employee_id 员工编号
     * @return 员工信息
     * @throws SQLException
     */
    public static Employee findById(Connection conn, int employee_id) throws SQLException {
        String sql = "select * from employee where employee_id = ?";
        PreparedStatement pstmt = conn.prepareStatement(sql);
        pstmt.setInt(1, employee_id);
        ResultSet rs = pstmt.executeQuery();
        Employee employee = null;
        if (rs.next()) {
            employee = new Employee();
            employee.setEmployee_id(rs.getInt("employee_id"));
            employee.setName(rs.getString("name"));
            employee.setGender(rs.getString("gender"));
            employee.setBirthday(rs.getString("birthday"));
            employee.setDepartment_id(rs.getInt("department_id"));
        }
        return employee;
    }

    /**
     * 查询所有员工信息
     *
     * @param conn 数据库连接
     * @return 员工信息列表
     * @throws SQLException
     */
    public static List<Employee> findAll(Connection conn) throws SQLException {
        String sql = "select * from employee";
        PreparedStatement pstmt = conn.prepareStatement(sql);
        ResultSet rs = pstmt.executeQuery();
        List<Employee> employeeList = new ArrayList<>();
        while (rs.next()) {
            Employee employee = new Employee();
            employee.setEmployee_id(rs.getInt("employee_id"));
            employee.setName(rs.getString("name"));
            employee.setGender(rs.getString("gender"));
            employee.setBirthday(rs.getString("birthday"));
            employee.setDepartment_id(rs.getInt("department_id"));
            employeeList.add(employee);
        }
        return employeeList;
    }

    /**
     * 根据部门编号查询该部门所有员工信息
     *
     * @param conn          数据库连接
     * @param department_id 部门编号
     * @return 员工信息列表
     * @throws SQLException
     */
    public static List<Employee> findByDepartmentId(Connection conn, int department_id) throws SQLException {
        String sql = "select * from employee where department_id = ?";
        PreparedStatement pstmt = conn.prepareStatement(sql);
        pstmt.setInt(1, department_id);
        ResultSet rs = pstmt.executeQuery();
        List<Employee> employeeList = new ArrayList<>();
        while (rs.next()) {
            Employee employee = new Employee();
            employee.setEmployee_id(rs.getInt("employee_id"));
            employee.setName(rs.getString("name"));
            employee.setGender(rs.getString("gender"));
            employee.setBirthday(rs.getString("birthday"));
            employee.setDepartment_id(rs.getInt("department_id"));
            employeeList.add(employee);
        }
        return employeeList;
    }
}

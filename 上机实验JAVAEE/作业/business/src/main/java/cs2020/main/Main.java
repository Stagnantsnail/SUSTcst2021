package cs2020.main;
import cs2020.dao.DepartmentDao;
import cs2020.dao.EmployeeDao;
import cs2020.entity.Department;
import cs2020.entity.Employee;
import cs2020.utils.DbUtil;

import java.sql.Connection;
import java.sql.SQLException;
import java.util.List;

public class Main {
    public static void main(String[] args) {
        Connection conn = DbUtil.getConnection();

        // 添加部门信息
        Department department1 = new Department();
        department1.setName("财务部");
        department1.setLeader("张三");
        department1.setManpower(10);
        department1.setDuty("负责公司财务管理");
        try {
            DepartmentDao.add(conn, department1);
        } catch (SQLException e) {
            e.printStackTrace();
        }

        // 查询所有部门信息
        List<Department> departmentList = null;
        try {
            departmentList = DepartmentDao.findAll(conn);
        } catch (SQLException e) {
            e.printStackTrace();
        }
        System.out.println("所有部门信息：");
        for (Department department : departmentList) {
            System.out.println(department);
        }

        // 根据部门编号查询部门信息
        Department department2 = null;
        try {
            department2 = DepartmentDao.findById(conn, 1);
        } catch (SQLException e) {
            e.printStackTrace();
        }
        System.out.println("部门编号为 1 的部门信息：");
        System.out.println(department2);

        // 更新部门信息
        department2.setLeader("李四");
        try {
            DepartmentDao.update(conn, department2);
        } catch (SQLException e) {
            e.printStackTrace();
        }

        // 删除部门信息
        try {
            DepartmentDao.delete(conn, 2);
        } catch (SQLException e) {
            e.printStackTrace();
        }

        // 添加员工信息
        Employee employee1 = new Employee();
        employee1.setName("张三");
        employee1.setGender("男");
        employee1.setBirthday("1990-01-01");
        employee1.setDepartment_id(1);
        try {
            EmployeeDao.add(conn, employee1);
        } catch (SQLException e) {
            e.printStackTrace();
        }

        // 查询所有员工信息
        List<Employee> employeeList = null;
        try {
            employeeList = EmployeeDao.findAll(conn);
        } catch (SQLException e) {
            e.printStackTrace();
        }
        System.out.println("所有员工信息：");
        for (Employee employee : employeeList) {
            System.out.println(employee);
        }

        // 根据员工编号查询员工信息
        Employee employee2 = null;
        try {
            employee2 = EmployeeDao.findById(conn, 1);
        } catch (SQLException e) {
            e.printStackTrace();
        }
        System.out.println("员工编号为 1 的员工信息：");
        System.out.println(employee2);

        // 更新员工信息
        employee2.setGender("女");
        try {
            EmployeeDao.update(conn, employee2);
        } catch (SQLException e) {
            e.printStackTrace();
        }

        // 删除员工信息
        try {
            EmployeeDao.delete(conn, 2);
        } catch (SQLException e) {
            e.printStackTrace();
        }

        DbUtil.closeConnection(conn);
    }
}
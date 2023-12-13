package cs2020.dao;

import cs2020.entity.Department;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class DepartmentDao {

    /**
     * 添加部门信息
     * @param conn 数据库连接
     * @param department 部门信息
     * @throws SQLException
     */
    public static void add(Connection conn, Department department) throws SQLException {
        String sql = "insert into department(name, leader, manpower, duty) values(?, ?, ?, ?)";
        PreparedStatement pstmt = conn.prepareStatement(sql);
        pstmt.setString(1, department.getName());
        pstmt.setString(2, department.getLeader());
        pstmt.setInt(3, department.getManpower());
        pstmt.setString(4, department.getDuty());
        pstmt.executeUpdate();
    }

    /**
     * 根据部门编号删除部门信息
     * @param conn 数据库连接
     * @param department_id 部门编号
     * @throws SQLException
     */
    public static void delete(Connection conn, int department_id) throws SQLException {
        String sql = "delete from department where department_id = ?";
        PreparedStatement pstmt = conn.prepareStatement(sql);
        pstmt.setInt(1, department_id);
        pstmt.executeUpdate();
    }

    /**
     * 更新部门信息
     * @param conn 数据库连接
     * @param department 部门信息
     * @throws SQLException
     */
    public static void update(Connection conn, Department department) throws SQLException {
        String sql = "update department set name = ?, leader = ?, manpower = ?, duty = ? where department_id = ?";
        PreparedStatement pstmt = conn.prepareStatement(sql);
        pstmt.setString(1, department.getName());
        pstmt.setString(2, department.getLeader());
        pstmt.setInt(3, department.getManpower());
        pstmt.setString(4, department.getDuty());
        pstmt.setInt(5, department.getDepartment_id());
        pstmt.executeUpdate();
    }

    /**
     * 根据部门编号查询部门信息
     * @param conn 数据库连接
     * @param department_id 部门编号
     * @return 部门信息
     * @throws SQLException
     */
    public static Department findById(Connection conn, int department_id) throws SQLException {
        String sql = "select * from department where department_id = ?";
        PreparedStatement pstmt = conn.prepareStatement(sql);
        pstmt.setInt(1, department_id);
        ResultSet rs = pstmt.executeQuery();
        Department department = null;
        if (rs.next()) {
            department = new Department();
            department.setDepartment_id(rs.getInt("department_id"));
            department.setName(rs.getString("name"));
            department.setLeader(rs.getString("leader"));
            department.setManpower(rs.getInt("manpower"));
            department.setDuty(rs.getString("duty"));
        }
        return department;
    }

    /**
     * 查询所有部门信息
     * @param conn 数据库连接
     * @return 部门信息列表
     * @throws SQLException
     */
    public static List<Department> findAll(Connection conn) throws SQLException {
        String sql = "select * from department";
        PreparedStatement pstmt = conn.prepareStatement(sql);
        ResultSet rs = pstmt.executeQuery();
        List<Department> departmentList = new ArrayList<>();
        while (rs.next()) {
            Department department = new Department();
            department.setDepartment_id(rs.getInt("department_id"));
            department.setName(rs.getString("name"));
            department.setLeader(rs.getString("leader"));
            department.setManpower(rs.getInt("manpower"));
            department.setDuty(rs.getString("duty"));
            departmentList.add(department);
        }
        return departmentList;
    }
}
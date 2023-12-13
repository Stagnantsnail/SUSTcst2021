package cs2020.entity;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class Department {
    private int department_id; // 部门编号
    private String name; // 部门名称
    private String leader; // 部门负责人
    private int manpower; // 部门编制
    private String duty; // 部门职责

    public int getDepartment_id() {
        return department_id;
    }

    public void setDepartment_id(int department_id) {
        this.department_id = department_id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getLeader() {
        return leader;
    }

    public void setLeader(String leader) {
        this.leader = leader;
    }

    public int getManpower() {
        return manpower;
    }

    public void setManpower(int manpower) {
        this.manpower = manpower;
    }

    public String getDuty() {
        return duty;
    }

    public void setDuty(String duty) {
        this.duty = duty;
    }

    /**
     * 查询所有部门信息
     * @param conn 数据库连接
     * @return 部门列表
     * @throws SQLException
     */
    public static List<Department> findAll(Connection conn) throws SQLException {
        List<Department> departmentList = new ArrayList<>();
        String sql = "SELECT * FROM department";
        PreparedStatement pstmt = conn.prepareStatement(sql);
        ResultSet rs = pstmt.executeQuery();
        while (rs.next()) {
            Department department = new Department();
            department.setDepartment_id(rs.getInt("department_id"));
            department.setName(rs.getString("name"));
            department.setLeader(rs.getString("leader"));
            department.setManpower(rs.getInt("manpower"));
            department.setDuty(rs.getString("duty"));
            departmentList.add(department);
        }
        rs.close();
        pstmt.close();
        return departmentList;
    }

    /**
     * 根据部门编号查询部门信息
     * @param conn 数据库连接
     * @param department_id 部门编号
     * @return 部门对象
     * @throws SQLException
     */
    public static Department findById(Connection conn, int department_id) throws SQLException {
        Department department = null;
        String sql = "SELECT * FROM department WHERE department_id=?";
        PreparedStatement pstmt = conn.prepareStatement(sql);
        pstmt.setInt(1, department_id);
        ResultSet rs = pstmt.executeQuery();
        if (rs.next()) {
            department = new Department();
            department.setDepartment_id(rs.getInt("department_id"));
            department.setName(rs.getString("name"));
            department.setLeader(rs.getString("leader"));
            department.setManpower(rs.getInt("manpower"));
            department.setDuty(rs.getString("duty"));
        }
        rs.close();
        pstmt.close();
        return department;
    }

    /**
     * 添加部门信息
     * @param conn 数据库连接
     * @param department 部门对象
     * @throws SQLException
     */
    public static void add(Connection conn, Department department) throws SQLException {
        String sql = "INSERT INTO department(name, leader, manpower, duty) VALUES(?, ?, ?, ?)";
        PreparedStatement pstmt = conn.prepareStatement(sql);
        pstmt.setString(1, department.getName());
        pstmt.setString(2, department.getLeader());
        pstmt.setInt(3, department.getManpower());
        pstmt.setString(4, department.getDuty());
        pstmt.executeUpdate();
        pstmt.close();
    }

    /**
     * 更新部门信息
     * @param conn 数据库连接
     * @param department 部门对象
     * @throws SQLException
     */
    public static void update(Connection conn, Department department) throws SQLException {
        String sql = "UPDATE department SET name=?, leader=?, manpower=?, duty=? WHERE department_id=?";
        PreparedStatement pstmt = conn.prepareStatement(sql);
        pstmt.setString(1, department.getName());
        pstmt.setString(2, department.getLeader());
        pstmt.setInt(3, department.getManpower());
        pstmt.setString(4, department.getDuty());
        pstmt.setInt(5, department.getDepartment_id());
        pstmt.executeUpdate();
        pstmt.close();
    }

    /**
     * 删除部门信息
     * @param conn 数据库连接
     * @param department_id 部门编号
     * @throws SQLException
     */
    public static void delete(Connection conn, int department_id) throws SQLException {
        String sql = "DELETE FROM department WHERE department_id=?";
        PreparedStatement pstmt = conn.prepareStatement(sql);
        pstmt.setInt(1, department_id);
        pstmt.executeUpdate();
        pstmt.close();
    }
}

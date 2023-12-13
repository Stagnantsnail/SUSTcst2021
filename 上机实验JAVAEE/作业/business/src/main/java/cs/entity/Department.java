package cs.entity;

import java.sql.Connection;

public class Department {
    private int id;
    private int department_id;
    private String name;
    private String leader;
    private int manpower;
    private String duty;

    public static void update(Connection conn, Department department) {
    }

    public String getName() {
        return name;
    }
    public String getLeader(){
        return leader;
    }
    public String getDuty() {
        return duty;
    }
    public int getDepartment_id() {
        return department_id;
    }
    public int getId() {
        return id;
    }
    public int getManpower() {
        return manpower;
    }

    public void setId(int id) {
        this.id = id;
    }

    public void setDepartment_id(int department_id) {
        this.department_id = department_id;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setLeader(String leader) {
        this.leader = leader;
    }

    public void setManpower(int manpower) {
        this.manpower = manpower;
    }

    public void setDuty(String duty) {
        this.duty = duty;
    }

    @Override
    public String toString() {
        return "Department{" +
                "id=" + id +
                ", department_id=" + department_id +
                ", name='" + name + '\'' +
                ", leader='" + leader + '\'' +
                ", manpower=" + manpower +
                ", duty='" + duty + '\'' +
                '}';
    }
    // 构造方法、getter和setter方法、toString方法
    // ...
}
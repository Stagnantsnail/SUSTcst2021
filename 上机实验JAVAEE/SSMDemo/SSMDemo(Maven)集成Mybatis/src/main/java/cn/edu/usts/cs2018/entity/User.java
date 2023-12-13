package cn.edu.usts.cs2018.entity;

import java.util.Date;

/**
 * @program: springmvcdemo
 * @description: User类
 * @author: Mr.Lu, DCE, USTS.
 * @create: 2020-04-16 13:29
 **/
public class User {
    private int id;
    private String userName;
    private String realName;
    private String password;
    private String telephone;
    private String address;
    private Date birthday;
    private String department;            // 部门

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getUserName() {
        return userName;
    }

    public void setUserName(String name) {
        this.userName = name;
    }

    public String getRealName() {
        return realName;
    }

    public void setRealName(String realName) {
        this.realName = realName;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    public String getTelphone() {
        return telephone;
    }

    public void setTelphone(String telphone) {
        this.telephone = telephone;
    }

    public String getAddress() {
        return address;
    }

    public void setAddress(String address) {
        this.address = address;
    }

    public Date getBirthday() {
        return birthday;
    }

    public void setBirthday(Date birthday) {
        this.birthday = birthday;
    }

    public String getDepartment() {
        return department;
    }

    public void setDepartment(String dept) {
        this.department = dept;
    }

    public User() {
    }

    public User(int id, String name, String password) {
        this.id = id;
        this.userName = name;
        this.password = password;
    }

    public User(String name, String password) {
        this.userName = name;
        this.password = password;
    }

    public User(int id, String name, String realName, String password, String telephone,
                String address, Date birthday, String dept) {
        this.id = id;
        this.userName = name;
        this.realName = realName;
        this.password = password;
        this.telephone = telephone;
        this.address = address;
        this.birthday = birthday;
        this.department = dept;
    }

    @Override
    public String toString() {
        return "[" + id + ", " + userName + ", " +password +", "+ realName + ", " +
                telephone + ", " + address + ", " +
                birthday + ", " +   department + "]";
    }
}
/*
SQL Script:
DROP TABLE IF EXISTS `users`;
CREATE TABLE `users` (
  `id` int(11) NOT NULL AUTO_INCREMENT,
  `username` varchar(20) DEFAULT NULL COMMENT '用户名',
  `realname` varchar(20) DEFAULT NULL,
  `password` varchar(255) DEFAULT NULL COMMENT '口令',
  `telephone` varchar(15) DEFAULT NULL COMMENT '联系电话',
  `address` varchar(255) DEFAULT NULL,
  `birthday` date DEFAULT NULL COMMENT '出生日期',
  `department` varchar(20) DEFAULT NULL COMMENT '部门',
  PRIMARY KEY (`id`)
) ENGINE=InnoDB AUTO_INCREMENT=1000 DEFAULT CHARSET=utf8;

-- ----------------------------
-- Records of users
-- ----------------------------
INSERT INTO `users` VALUES ('1001', 'admin', 'admin', 'qazqwer', '13755050303', '长江路777号', '1991-10-12', '信息部');
INSERT INTO `users` VALUES ('1002', 'tom', 'tom', 'tom987', '13776030303', '人民路777号', '1990-12-12', '采购部');
INSERT INTO `users` VALUES ('1003', 'smith', 'smith', 'smith909', '18909090989', '中山路888号', '1991-02-02', '研发部');
INSERT INTO `users` VALUES ('1402', 'Smith', 'Smith', 'smmith123', '18998987654', '人民路36号', '1992-10-09', '行政部');
INSERT INTO `users` VALUES ('1403', 'Smith', 'Smith', 'smmith123', '18998987654', '人民路36号', '1992-10-09', '行政部');
*/

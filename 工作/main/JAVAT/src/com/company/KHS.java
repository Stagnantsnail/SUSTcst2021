package com.company;

import util.JDBC;
import util.JDBCN;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.Scanner;

public class KHS {

    private static Scanner sc = new Scanner(System.in);

    public static void main(String[] args) throws SQLException {
        while (true) {
            System.out.println("请选择操作：");
            System.out.println("1. 添加;2. 删除;3. 修改;4. 查询;5. 退出");
            int choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {
                case 1:
                    addProduct();
                    break;
                case 2:
                    deleteProduct();
                    break;
                case 3:
                    updateProduct();
                    break;
                case 4:
                    queryAllProducts();
                    break;
                case 5:
                    System.out.println("退出程序");
                    return;
                default:
                    System.out.println("无效的选择，请重新输入");
            }
        }
    }

    private static void addProduct() {
        System.out.println("请输入学员信息");
        System.out.println("学号：");
        String code = sc.next();
        System.out.println("姓名：");
        String sname = sc.next();
        System.out.println("班级：");
        String cname = sc.next();
        System.out.println("学科：");
        String stype = sc.next();
        System.out.println("分数：");
        double score = sc.nextDouble();

        try (Connection conn = JDBCN.getConnection()) {
            addProduct(conn, code, sname, cname, stype, score);
            System.out.println("新增成功");
        } catch (SQLException e) {
            System.err.println("数据库操作失败：" + e.getMessage());
        }
    }

    private static void addProduct(Connection conn, String code, String sname, String cname, String stype, double score) throws SQLException {
        int maxSid = JDBCN.getMaxSid(conn);

        if (JDBCN.isCodeDuplicate(conn, code, cname)) {
            System.out.println("学号在班级中已存在！");
            return;
        }

        //补5位
        code = String.format("%05d", Integer.parseInt(code));

        String sql = "INSERT INTO TB_PRODUCT (sid, code, sname, cname, stype, score) VALUES (?, ?, ?, ?, ?, ?)";
        try (PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setInt(1, maxSid + 1);
            pstmt.setString(2, code);
            pstmt.setString(3, sname);
            pstmt.setString(4, cname);
            pstmt.setString(5, stype);
            pstmt.setDouble(6, score);
            pstmt.executeUpdate();
        }
    }

    private static void deleteProduct() {
        System.out.println("请输入要删除的班级");
        String cname = sc.next();
        System.out.println("请输入要删除的学号：");
        String code = sc.next();

        try (Connection conn = JDBCN.getConnection()) {
            if (JDBCN.deleteProduct(conn, code, cname)) {
                System.out.println("删除成功");
            } else {
                System.out.println("删除失败");
            }
        } catch (SQLException e) {
            System.err.println("数据库操作失败：" + e.getMessage());
        }
    }

    private static void updateProduct() {
        System.out.println("请输入要修改人的班级：");
        String cname = sc.next();
        System.out.println("请输入要修改的学号：");
        String code = sc.next();
        System.out.println("请输入新的姓名：");
        String sname = sc.next();
        System.out.println("请输入新的学科：");
        String stype = sc.next();
        System.out.println("请输入新的分数：");
        double score = sc.nextDouble();

        try (Connection conn = JDBCN.getConnection()) {
            if (JDBCN.updateProduct(conn, code, sname, cname, stype, score)) {
                System.out.println("修改成功");
            } else {
                System.out.println("修改失败");
            }
        } catch (SQLException e) {
            System.err.println("数据库操作失败：" + e.getMessage());
        }
    }

    private static void queryAllProducts() {
        try (Connection conn = JDBCN.getConnection()) {
            JDBCN.queryAllProducts(conn);
        } catch (SQLException e) {
            System.err.println("数据库操作失败：" + e.getMessage());
        }
    }
}

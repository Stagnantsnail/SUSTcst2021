package com.company;

import util.JDBC;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.Scanner;
import java.sql.Statement;

public class T202410111520 {
    private static Scanner sc = new Scanner(System.in);

    public static void main(String[] args) {
        try {
            while (true) {
                System.out.println("请选择操作：");
                System.out.println("1. 添加;2. 删除;3. 修改;4. 查询;5. 退出");
                String str = sc.next();

                if (str.equals("1")) {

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

                    try (Connection conn = JDBC.getConnection()) {
                        if (isCodeDuplicate(conn, code, cname)) {
                            System.out.println("学号在班级中已存在！");
                            return; // 退出当前方法
                        }

                        // 补5位
                        code = String.format("%05d", Integer.parseInt(code));

                        int maxSid = getMaxSid(conn);

                        // 构建 SQL 语句
                        String sql = "INSERT INTO TB_PRODUCT (sid, code, sname, cname, stype, score) VALUES (" + (maxSid + 1) + ", '" + code + "', '" + sname + "', '" + cname + "', '" + stype + "', " + score + ")";

                        Statement stmt = conn.createStatement();
                        int rowsAffected = stmt.executeUpdate(sql);

                        if (rowsAffected > 0) {
                            System.out.println("新增成功");
                        } else {
                            System.out.println("新增失败");
                        }
                    } catch (SQLException e) {
                        System.err.println("数据库操作失败");
                        e.printStackTrace();
                    }
                } else if (str.equals("2")) {
                    System.out.println("请输入要删除的班级：");
                    String cname = sc.next();
                    System.out.println("请输入要删除的学号：");
                    String code = sc.next();

                    try (Connection conn = JDBC.getConnection()) {
                        if (!isCodeInClass(conn, code, cname)) {
                            System.out.println("该学号在班级中不存在！");
                            continue;
                        }

                        System.out.println("确认删除学员吗？(Y/N)");
                        String confirm = sc.next();
                        if ("Y".equalsIgnoreCase(confirm)) {
                            String sql = "DELETE FROM TB_PRODUCT WHERE code = ? AND cname = ?";
                            PreparedStatement pstmt = conn.prepareStatement(sql);
                            pstmt.setString(1, code);
                            pstmt.setString(2, cname);
                            int rowsAffected = pstmt.executeUpdate();
                            if (rowsAffected > 0) {
                                System.out.println("删除成功");
                            } else {
                                System.out.println("删除失败");
                            }
                        } else {
                            System.out.println("取消删除");
                        }
                    } catch (SQLException e) {
                        System.err.println("数据库操作失败");
                    }
                } else if (str.equals("3")) {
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

                    try (Connection conn = JDBC.getConnection()) {
                        String sql = "UPDATE TB_PRODUCT SET sname = '" + sname + "', stype = '" + stype + "', score = " + score + " WHERE code = '" + code + "' AND cname = '" + cname + "'";

                        Statement stmt = conn.createStatement();
                        int rowsAffected = stmt.executeUpdate(sql);

                        if (rowsAffected > 0) {
                            System.out.println("修改成功");
                        } else {
                            System.out.println("修改失败");
                        }
                    } catch (SQLException e) {
                        System.err.println("数据库操作失败");
                        e.printStackTrace();
                    }
                } else if (str.equals("4")) {
                    try (Connection conn = JDBC.getConnection()) {
                        String sql = "SELECT * FROM TB_PRODUCT ORDER BY cname DESC, stype DESC, score DESC";
                        ResultSet rs = JDBC.getRs(sql);
                        System.out.println("学号   姓名 班级 科目 分数");

                        while (rs.next()) {
                            String outPrint = "";
                            for (int i = 2; i <= 6; i++) {
                                outPrint += rs.getString(i) + "\t";
                            }
                            System.out.println(outPrint);
                        }
                    } catch (SQLException e) {
                        System.err.println("数据库操作失败：" + e.getMessage());
                    }
                } else if (str.equals("5")) {
                    System.out.println("退出程序");
                    return;
                } else {
                    System.out.println("无效的选择，请重新输入");
                }
            }
        } catch (Exception e) {
            System.out.println("重新输入");
        }
    }

    private static int getMaxSid(Connection conn) throws SQLException {
        String sql = "SELECT MAX(sid) FROM TB_PRODUCT";
        try (PreparedStatement pstmt = conn.prepareStatement(sql);
             ResultSet rs = pstmt.executeQuery()) {
            if (rs.next()) {
                int maxSid = rs.getInt(1);
                return maxSid == 0 ? 0 : maxSid;
            }
        }
        return 0;
    }

    private static boolean isCodeDuplicate(Connection conn, String code, String cname) throws SQLException {
        String sql = "SELECT COUNT(*) FROM TB_PRODUCT WHERE code = ? AND cname = ?";
        try (PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setString(1, code);
            pstmt.setString(2, cname);
            try (ResultSet rs = pstmt.executeQuery()) {
                if (rs.next()) {
                    return rs.getInt(1) > 0;
                }
            }
        }
        return false;
    }

    private static boolean isCodeInClass(Connection conn, String code, String cname) throws SQLException {
        String sql = "SELECT COUNT(*) FROM TB_PRODUCT WHERE code = ? AND cname = ?";
        try (PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setString(1, code);
            pstmt.setString(2, cname);
            try (ResultSet rs = pstmt.executeQuery()) {
                if (rs.next()) {
                    return rs.getInt(1) > 0;
                }
            }
        }
        return false;
    }
}
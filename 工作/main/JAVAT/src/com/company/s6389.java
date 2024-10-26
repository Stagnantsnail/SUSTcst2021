package com.company;

import util.JDBC;

import java.sql.*;
import java.util.Scanner;

public class s6389 {
    private static Scanner sc = new Scanner(System.in);

    public static void main(String[] args) {
        try {
            while (true) {
                System.out.println("请选择操作：");
                System.out.println("1. 新增商品;2. 修改商品;3. 展示所有商品;4. 删除商品;5. 退出");
                String str = sc.next();
                if (str.equals("1")) {
                    System.out.println("请输入商品信息");
                    System.out.println("商品编号：");
                    String goodscode = sc.next();
                    System.out.println("商品名称：");
                    String goodsname = sc.next();
                    System.out.println("商品说明：");
                    String remark = sc.next();
                    System.out.println("所属类型：");
                    String goodstype = sc.next();
                    System.out.println("商品价格：");
                    double price = sc.nextDouble();

                    try (Connection conn = JDBC.getConnection()) {
                        if (isCodeDuplicate(conn, goodscode)) {
                            System.err.println("商品已存在，请重新录入！");
                            return; // 退出当前方法
                        }
                        goodscode = String.format("%05d", Integer.parseInt(goodscode));
                        int maxSid = getMaxSid(conn);
                        String sql = "INSERT INTO TB_PRODUCT  VALUES (" + (maxSid + 1) + ", '" + goodscode + "', '" + goodsname + "', '" + remark + "', '" + goodstype + "', " + price + ")";
                        Statement stmt = conn.createStatement();
                        int rowsAffected = stmt.executeUpdate(sql);
                        if (rowsAffected > 0) {
                            System.out.println("新增成功");
                        } else {
                            System.out.println("新增失败");
                        }
                    } catch (SQLException e) {
                        System.err.println("数据库操作失败");
                    }
                }else if (str.equals("2")) {
                    System.out.println("请输入要修改的商品编号：");
                    String goodscode = sc.next();
                    System.out.println("请输入新的名称：");
                    String goodsname = sc.next();
                    System.out.println("请输入新的价格：");
                    double price = sc.nextDouble();
                    try (Connection conn = JDBC.getConnection()) {
                        String sql = "UPDATE TB_PRODUCT SET goodsname = '" + goodsname + "', price = '" + price + "'  WHERE goodscode = '" + goodscode + "' ";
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
                }else if (str.equals("3")) {
                    try (Connection conn = JDBC.getConnection()) {
                        String sql = "SELECT * FROM TB_PRODUCT ORDER BY  PRICE DESC";
                        ResultSet rs = JDBC.getRs(sql);
                        System.out.println("商品编号 商品名称 商品说明 所属类型 商品价格");
                        while (rs.next()) {
                            String outPrint = "";
                            for (int i = 2; i <= 6; i++) {
                                outPrint += rs.getString(i) + "\t";
                            }
                            System.out.println(outPrint);
                        }
                    } catch (SQLException e) {
                        System.err.println("数据库操作失败" );
                    }
                }else if (str.equals("4")) {
                    System.out.println("请输入要删除的商品编号：");
                    String goodscode = sc.next();
                    try (Connection conn = JDBC.getConnection()) {
                        if (!isCodeInClass(conn, goodscode)) {
                            System.err.println("该编号在商品中不存在！");
                            continue;
                        }
                        System.out.println("确认删除商品吗？(Y/N)");
                        String confirm = sc.next();
                        if ("Y".equalsIgnoreCase(confirm)) {
                            String sql = "DELETE FROM TB_PRODUCT WHERE goodscode = ?";
                            PreparedStatement pstmt = conn.prepareStatement(sql);
                            pstmt.setString(1, goodscode);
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
                }else if (str.equals("5")) {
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
    private static boolean isCodeDuplicate(Connection conn, String goodscode) throws SQLException {
        String sql = "SELECT COUNT(*) FROM TB_PRODUCT WHERE GOODSCODE = ?";
        try (PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setString(1, goodscode);
            try (ResultSet rs = pstmt.executeQuery()) {
                if (rs.next()) {
                    return rs.getInt(1) > 0;
                }
            }
        }
        return false;
    }
    private static boolean isCodeInClass(Connection conn, String goodscode) throws SQLException {
        String sql = "SELECT COUNT(*) FROM TB_PRODUCT WHERE goodscode = ?";
        try (PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setString(1, goodscode);
            try (ResultSet rs = pstmt.executeQuery()) {
                if (rs.next()) {
                    return rs.getInt(1) > 0;
                }
            }
        }
        return false;
    }
}

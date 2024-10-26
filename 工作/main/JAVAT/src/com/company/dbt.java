package com.company;

import util.JDBC;
import java.sql.ResultSet;
import java.util.Scanner;

public class dbt {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("请输入1查询2新增3修改4删除5最好成绩6各科最好成绩");
        String str=sc.next();

        try{
            if(str.equals("1")){
                String sql="select a.sid,a.sname,a.ssex,to_char(a.sage,'yyyy/mm/dd'),c.cname,b.score,d.tname from student a\n" +
                        "left join sc b on a.sid=b.sid\n" +
                        "left join course c on b.cid=c.cid\n" +
                        "left join teacher d on c.tid=d.tid";
                ResultSet rs = JDBC.getRs(sql);
                System.out.println("学号 姓名 性别 出生年月   科目 成绩 老师");
                while (rs.next()){
                    String outPrint="";
                    for(int i=1;i<8;i++){
                        outPrint+=rs.getString(i)+"\t";
                    }
                    System.out.println(outPrint);
                }
            }else if(str.equals("2")){
                System.out.println("请输入学员信息");
                System.out.println("学号：");
                String strsid=sc.next();
                System.out.println("姓名：");
                String strsname=sc.next();
                System.out.println("性别");
                String strssex=sc.next();
                System.out.println("出生年月日YYYY-MM-DD");
                String strsage=sc.next();
                String sql="insert into Student values('"+strsid+"' , '"+strsname+"' , TO_DATE('"+strsage+"','YYYY-MM-DD') , '"+strssex+"')";
                if(JDBC.addEditDel(sql)>0){
                    System.out.println("新增成功");
                }else {
                    System.out.println("新增失败");
                }
            }else if(str.equals("3")){
                System.out.println("请输入要修改的学生信息");
                System.out.println("学号：");
                String strsid=sc.next();
                System.out.println("姓名：");
                String strsname=sc.next();
                System.out.println("性别");
                String strssex=sc.next();
                System.out.println("出生年月日YYYY-MM-DD");
                String strsage=sc.next();
                String sql="update student set sname='"+strsname+"' ,ssex ='"+strssex+"' , sage=to_date('"+strsage+"','YYYY-MM-DD')   where sid='"+strsid+"'";
                System.out.println(sql);
                if(JDBC.addEditDel(sql)>0){
                    System.out.println("修改成功");
                }else {
                    System.out.println("修改失败");
                }
            }else if(str.equals("4")){
                System.out.println("请输入要删除的学生信息");
                System.out.println("学号：");
                String strsid=sc.next();
                String sql="delete from student where sid = '"+strsid+"'";
                if(JDBC.addEditDel(sql)>0){
                    System.out.println("删除成功");
                }else {
                    System.out.println("删除失败");
                }
            }else if(str.equals("5")){
                String sql="select a.sid,a.sname,a.ssex,to_char(a.sage,'yyyy/mm/dd'),c.cname,b.score,d.tname from student a\n" +
                        "left join sc b on a.sid=b.sid\n" +
                        "left join course c on b.cid=c.cid\n" +
                        "left join teacher d on c.tid=d.tid\n"+
                        "where score=(select max(score) from sc)";
                ResultSet rs = JDBC.getRs(sql);
                System.out.println("学号 姓名 性别 出生年月     科目 成绩 老师");
                while (rs.next()){
                    String outPrint="";
                    for(int i=1;i<8;i++){
                        outPrint+=rs.getString(i)+"\t";
                    }
                    System.out.println(outPrint);
                }
            }else if(str.equals("6")){
                String sql="    select a.sid,b.sname,b.ssex,to_char(sysdate,'yyyy')-to_char(b.sage,'yyyy'),c.cname,e.maxscore,d.tname from sc a\n" +
                        "    inner join (select cid,max(score) maxscore from sc group by cid) e on a.cid=e.cid and a.score=e.maxscore\n" +
                        "    left join student b on a.sid=b.sid\n" +
                        "    left join course c on a.cid=c.cid\n" +
                        "    left join teacher d on c.cid=d.tid";
                ResultSet rs = JDBC.getRs(sql);
                System.out.println("学号 姓名 性别 年龄 科目 成绩 老师");
                while (rs.next()){
                    String outPrint="";
                    for(int i=1;i<8;i++){
                        outPrint+=rs.getString(i)+"\t";
                    }
                    System.out.println(outPrint);
                }
            }else {
                System.err.println("error");
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
        main(args);
    }
}

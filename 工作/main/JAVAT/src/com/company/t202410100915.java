package com.company;

import java.util.Scanner;

public class t202410100915 {
    public static void main(String[] args) {
        int zs = 1;
        Scanner sc =new Scanner(System.in);
        System.out.print("请输入一串字符: ");
        String input1 = sc.nextLine();
        System.out.print("请输入一个整数: ");
        String input2 = sc.nextLine();
        int length = input1.length();
        zs = Integer.parseInt(input2);
        int count=0;
        if(length % zs !=0){
            count=length/zs+1;
        }else {
            count=length;
        }
        StringBuilder stringBuilder = new StringBuilder();
//        for(int i =0;i<count;i++){
//            System.out.println(stringBuilder(i*,(i+1)*zs)+"");
//        }
//        int zs=1;
//        try {
//            int length = input1.length();
//            zs = Integer.parseInt(input2);
//            StringBuilder sb = new StringBuilder();
//            for(int i=0;i<length;i+=zs){
//                int rem = zs-(i+zs>length?length-i:zs);
//                String sub =input1.substring(i,i+zs);
//                String pad =pad
//                sb.append(input1.charAt(i));
//                if((i+1)%zs==0&&i!=length-1){
//                    sb.append(" ");
//                }
//                if(i+zs<length){
//                    sb.append(" ");
//                }
////                System.out.println(sb);
//                for(int j =0;j<=zs;j++){
//                    sb.insert(0,"*");
//                }
//            }
//            System.out.println(sb);
//            for(int i=0;;){}
//
//        } catch (NumberFormatException e) {
//            System.err.println("不是一个整数，请重新输入。");
//        }
    }
}

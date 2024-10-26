package com.company;

import java.util.Scanner;

public class Main {

    public static void main(String[] args) {
        int a = 1;
        int b = 1;
        int fc = 0;
        Scanner scanner = new Scanner(System.in);
        boolean isValidInput = false;
        boolean hasSolution = false;

        while (!isValidInput || !hasSolution) {
            System.out.print("请输入一个整数: ");
            String input = scanner.nextLine();
            try {
                fc = Integer.parseInt(input);
                isValidInput = true;
            } catch (NumberFormatException e) {
                System.err.println("不是一个整数，请重新输入。");
                isValidInput = false;
                continue;
            }

            int del = b * b - 4 * a * (fc*-1);
            if (del < 0) {
                System.err.println("解不出，请重新输入。");
                hasSolution = false;
                isValidInput = false;
            } else {
                int c = 0;
                int i = 0;
                for(i=0;i<=fc;i++){
                    if(i*i+i==fc){
                        System.out.println("A的值为"+i);
                        c++;
                    }
                }
                if( c == 0 ){
                    System.err.println("解不出");
                }
            }//guofan out202410090907

        }
        scanner.close();
    }
}
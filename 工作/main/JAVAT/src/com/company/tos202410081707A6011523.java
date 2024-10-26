package com.company;

import java.util.Scanner;

public class tos202410081707A6011523 {
    public static void main(String[] args) {
//        Scanner sca = new Scanner(System.in);
//        System.out.println("一个数");
//        int input = sca.nextInt();
        try{
            Scanner sca = new Scanner(System.in);
            System.out.println("一个数");
            int sc = sca.nextInt();
            if(sc%2==0){
                for(int i=0;i<sc;i++){
                    for(int j=0;j<sc;j++){
                        System.out.print("# ");
                    }
                    System.out.println();
                }
            }
            else{



                for(int n=0;n<sc;n++){//1
                    for(int m=sc;n<=m;m--){
                        System.out.print("");
                    }
                    for(int m=0;m<=n;m++){
                        System.out.print("# ");
                    }
                    System.out.println();
                }
                for(int a=0;a<sc;a++){//直角
                    for(int b=sc;b>a;b--){
                        System.out.print("# ");
                    }
                    System.out.println();
                }


                for(int n=0;n<sc;n++){//2
                    for(int m=sc;n<m-1;m--){
                        System.out.print("  ");
                    }
                    for(int m=0;m<=n;m++){
                        System.out.print("# ");
                    }
                    System.out.println();
                }
                for(int a=0;a<sc;a++){
                    for(int b=0;b<a;b++){
                        System.out.print("  ");
                    }
                    for(int b=sc;b>a;b--){
                        System.out.print("# ");
                    }
                    System.out.println();
                }

                for(int n=0;n<sc;n++){ //3
                    for(int m=sc;n<m-1;m--){
                        System.out.print(" ");
                    }
                    for(int m=0;m<=n;m++){
                        System.out.print("# ");
                    }
                    System.out.println();
                }
                for(int a=0;a<sc;a++){
                    for(int b=0;b<a;b++){
                        System.out.print(" ");
                    }
                    for(int b=sc;b>a;b--){
                        System.out.print("# ");
                    }
                    System.out.println();
                }


                for(int n=0;n<sc;n++){//4
                    for(int m=sc;n<m;m--){
                        System.out.print("");
                    }
                    for(int m=0;m<n;m++){
                        System.out.print("# ");
                    }
                    System.out.println();
                }
                for(int a=0;a<sc;a++){//直角
                    for(int b=sc;b>a;b--){
                        System.out.print("# ");
                    }
                    System.out.println();
                }


                for(int n=0;n<sc;n++){//5
                    for(int m=sc;n<m-1;m--){
                        System.out.print("  ");
                    }
                    for(int m=0;m<=n;m++){
                        System.out.print("# ");
                    }
                    System.out.println();
                }
                for(int a=0;a<sc;a++){
                    for(int b=0;b<=a;b++){
                        System.out.print("  ");
                    }
                    for(int b=sc-1;b>a;b--){
                        System.out.print("# ");
                    }
                    System.out.println();
                }
            };
        } catch (Exception e) {
            e.printStackTrace();
        }

        main(args);
    }
}

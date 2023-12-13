package java0512;

/**
 * @author sunhang
 * @data 5/12 - 10:16
 */

import java.io.IOException;
import java.io.RandomAccessFile;
import java.util.Scanner;

public class JavaCoding14_2 {
    public static void main(String[] args) {
        int data[] = {-40,-100,86,78,0,92,100,200,300,500};
        try {
            RandomAccessFile sh =new RandomAccessFile("E:/inarray.txt","rw");
            sh.writeBoolean(true);
            for (int i=0;i<data.length;i++){
                sh.writeInt(data[i]);
            }
            Scanner sc=new Scanner(System.in);
            System.out.println("读取第几个数据?");
            int i=sc.nextInt();
            if(i<data.length){
                sh.seek(i);
                int da=data[i];
                System.out.println("第"+i+"个数据为"+da);
            }else {
                System.out.println("不存在序号为"+i+"的数");
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}

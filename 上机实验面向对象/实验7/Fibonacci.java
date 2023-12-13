package java0429;

import java.util.Scanner;

/**
 * @author sunhang
 * @data - 20:22
 */
public class Fibonacci {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int a[]=new int[n+1];
        a[1]=1;
        a[2]=1;
        int sum = 2;
        if (n==1) sum=1;
        if (n==2) sum=2;
        for(int i=3;i<=n;i++){
            a[i]=a[i-1]+a[i-2];
            sum+=a[i];
        }
        System.out.println("sum="+sum);

    }
}

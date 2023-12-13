package java0429;

import java.util.Scanner;

/**
 * @author sunhang
 * @data - 20:17
 */
public class Two_dimensional_arrays {
    public static void main(String[] args) {
    Scanner sc=new Scanner(System.in);
    System.out.println("Please enter the number of matrix rows");
    int rows=sc.nextInt();
    System.out.println("Please enter the number of matrix columns");
    int columns=sc.nextInt();
    int matrix[][] =new int[rows][columns];
    for(int i=0;i<rows;i++){
        for(int j=0;j<columns;j++){
            System.out.println("Please enter the matrix data");
            matrix[i][j]=sc.nextInt();
        }
    }
    for(int i=0;i<rows;i++){
        for(int j=0;j<columns;j++){
            System.out.print(matrix[i][j]+" ");
        }
        System.out.println();
    }
}

}

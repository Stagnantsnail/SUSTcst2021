package java0429;

/**
 * @author sunhang
 * @data - 20:10
 */
public class array {
    public static void main(String[] args) {
        int[] sh ={21,200,107,138};
        int sum = 0;
        for(int i = 0; i<sh.length; i ++){
            sum +=sh[i];
        }
        System.out.println("The sum of the arrays is:"+sum);
    }
}

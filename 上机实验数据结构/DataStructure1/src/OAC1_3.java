/**
 * @author sunhang
 * @data 2022/9/28 - 14:36
 */
import java.util.Arrays;
public class OAC1_3 {
    public static void main(String[] args) {
        int[] orig={2,1,2,0,0,1,0,7,1,3,8};
        int temp;
        for(int i=0,k=orig.length-1;i<k;i++,k--){
            temp=orig[i];
            orig[i]=orig[k];
            orig[k]=temp;
        }
        System.out.println(Arrays.toString(orig));
    }
}



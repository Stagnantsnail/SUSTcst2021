import java.util.ArrayList;
import java.util.Arrays;
public class SelectSort {
    public static void main(String[] args) {
        int[] arr = {101, 34, 119 ,1, 5, 22, 56, -12, -2, 10};
        System.out.println("原来的数组为");
        System.out.println(Arrays.toString(arr));
        selectSort(arr);
        System.out.println("选择排序后的数组：");
        System.out.println(Arrays.toString(arr));
    }
    public static void selectSort(int[] arr) {

        for (int i = 0; i < arr.length - 1; i++) {
            int minIndex = i; //最小值的下标
            int min = arr[i]; //最小值

            for (int j = i + 1; j < arr.length; j++) {
                if(min > arr[j]){ //假定的最小值并不是最小值
                    min = arr[j]; //重置min
                    minIndex = j; //重置minIndex
                }
            }
            //交换
            if(minIndex != i) {
                arr[minIndex] = arr[i]; //大的值交换到后面
                arr[i] = min; //第一个值变成最小值
            }
            //System.out.println("第" + (i+1) +"次交换后的数组：");
            //System.out.println(Arrays.toString(arr));
        }
    }
    public static void selectSort(ArrayList<Integer> arrayList) {

        for (int i = 0; i < arrayList.size() - 1; i++) {
            int minIndex = i; //最小值的下标
            int min = arrayList.get(i); //最小值

            for (int j = i + 1; j < arrayList.size(); j++) {
                if (min > arrayList.get(j)) { //假定的最小值并不是最小值
                    min = arrayList.get(j); //重置min
                    minIndex = j; //重置minIndex
                }
            }
            //交换
            if (minIndex != i) {
                arrayList.set(minIndex, arrayList.get(i)); //大的值交换到后面
                arrayList.set(i, min); //第一个值变成最小值
            }
        }
    }
    
}
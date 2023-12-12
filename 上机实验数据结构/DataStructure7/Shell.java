import java.util.Arrays;
import java.util.Scanner;

public class Shell<T> {
    public static void shellSort(Comparable[] a){
        // 1.根据数组a的长度,确定增长量h的初始值;
        int h = 1;
        while(h < a.length/2){
            h = 2* h +1;
        }

        while(h >= 1){
            for (int i = h;i < a.length;i++){
                for (int j = i; j >= h; j-=h) {
                    if (greater(a[j-h],a[j])) swap(a,j,j-h);
                }
            }
            h /= 2;
        }
    }

    public static void swap(Comparable[] a,int i,int j){
        Comparable temp = a[i];
        a[i] = a[j];
        a[j] = temp;
    }

    public static boolean greater(Comparable v,Comparable w){
        return v.compareTo(w) > 0;
    }

    public static void main(String[] args) {
        System.out.println("请输入几个数并用逗号隔开:");
        Scanner sc = new Scanner(System.in);//从键盘接收数据
        String str = sc.next().toString();//next()方式接收字符串
        String[] arr  = str.split(",");
        System.out.println("原顺序为"+Arrays.toString(arr));
        shellSort(arr);
        //键盘输入的方式
            Scanner input = new Scanner(System.in);
            System.out.println("请输入插入的数据:");
            int num = input.nextInt();
        // int index = arr.length-1;   //用来保存插入的下标，默认是最后一个位置
        // //遍历数组，寻找插入的位置
        // for(int i = 0;i < arr.length-1;i++)     //我们不需要比较那个预留的空间，所以i < arr.length-1
        // {
        //     if(arr[i] > num)    //一旦找到某个数比num大的，就表示num要插入到它的位置上
        //     {
        //         index = i;      //记录下标并退出循环
        //         break;
        //     }
        // }

        // //这个循环实现元素后移
        // for(int i = arr.length-1;i > index;i--) //要从倒数的最后一个元素开始后移
        // {
        //     arr[i] = arr[i-1];  //把前一个元素后移
        // }
        // arr[index] = num;

        System.out.println(Arrays.toString(arr));

        System.out.println("通过排序后"+Arrays.toString(arr));

    }
}


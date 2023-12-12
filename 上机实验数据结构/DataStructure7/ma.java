import java.util.Scanner;

public class ma {
    public static void main(String[] args) throws Exception{
        int[] d={52,56,88,95,56,21,20,01,07,138};
        int maxSize = 20;
        SeqList L =new SeqList(maxSize);
        for(int i =0;i<d.length;i++){
            RecordNode r = new RecordNode(d[i]);
            L.insert(L.length(), r);
        }
        System.out.println("排序前：");
        L.display();
        System.out.println("请选择排序方法：");
        System.out.println("1-冒泡排序");
        System.out.println("2-快速排序");
//        System.out.println("3-堆排序");
        Scanner s = new Scanner(System.in);
        int xz = s.nextInt();
        switch (xz) {
            case 1:
                L.bubbleSort();
                break;                 //冒泡排序
            case 2:
                L.quickSort();
                break;              //快速排序
            case 3:
//                L.heapSort();
                break;               //堆排序
        }
        System.out.println("排序后：");
        L.display();
    }
}

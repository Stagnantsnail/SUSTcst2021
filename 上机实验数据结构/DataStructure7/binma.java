import java.util.Scanner;

public class binma {
    static SeqList ST = null;
    public static void createSearchList() throws Exception{
    int maxSize=20;//查找表预分配空间的大小
    ST=new SeqList(maxSize);//创建查找表对象
    int curlen;//查找表的实际长度
    System. out.print("请输入列表长度:");
    Scanner sc = new Scanner(System. in);
    curlen = sc.nextInt();
    KeyType[ ] k = new KeyType[ curlen];
    System. out.print("请输入关键字全序列：");
    for(int i= 0;i< curlen;i++){//输入关键字序列
    k[i] = new KeyType(sc.nextInt());
    }
    for(int i = 0;i<curlen; i++){//记录顺序表
    RecordNode r = new RecordNode(k[i]);
    ST.insert(ST.length(),r);
    }
}
public static void main(String[ ] args) throws Exception {
    createSearchList();
    //创建查找表
    System. out.print("提示输入待查找的价格:"); 
    Scanner sc = new Scanner(System.in);
    KeyType key1 = new KeyType(sc.nextInt());
    System. out. println("获取到的价格的位置为"+ ST.binarySearch(key1));
    }
}

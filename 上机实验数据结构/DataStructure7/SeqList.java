public class SeqList{
    public RecordNode[]r;//顺序表记录结点数组
    public int curlen;//顺序表长度，即记录个数
    public SeqList() {
    }
    //顺序表的构造方法，构造一个存储空间容量为maxSize的顺序表
    public SeqList(int maxSize){
        this.r = new RecordNode[maxSize]; //为顺序表分配 maxSize个存储单元
        this.curlen =0;//置顺序表的当前长度为0
    }

    // 求顺序表中的数据元素个数并由函数返回其值
    public int length() {
        return curlen; // 返回顺序表的当前长度
    }

    //在当前顺序表的第1个结点之前插入一个RecordNode类型的结点x
    public void insert(int i, RecordNode x) throws Exception{
        if (curlen == r. length){
        throw new Exception("顺序表已满");
    }
    //判断顺序表是否已满
    if(i<0||i>curlen){//i小于0或者大于表长
        throw new Exception("插人位置不合理");
    }
    for(int j= curlen;j>i;j--){
    r[j]=r[j-1];//插入位置及之后的数据元素后移
    }
    r[i]=x;//插入x
    this.curlen++;//表长度增1
    }
    public void display() {    //输出数组元素
        for (int i = 0; i < this.curlen; i++) {
            System.out.print(" " + r[i].key.toString());
        }
        System.out.println();
    }

    public void bubbleSort(){//冒泡排序
        RecordNode temp;
        boolean flag = true;
        for(int i=1;i<this.curlen&&flag;i++){
            flag = false;
            for(int j =0;j<this.curlen-i;j++){
                if(r[j].key.compareTo(r[j+1].key)>0){//逆序交换
                    temp = r[j];
                    r[j]=r[j+1];
                    r[j+1]=temp;
                    flag = true;
                }
            }
        }
    }

    public int Partition(int i,int j){
        RecordNode pivot = r[i];
        while(i<j){
            while(i<j&&pivot.key.compareTo(r[j].key)<=0){
                j--;
            }
            if(i<j){
                r[i]=r[j];
                i++;
            }
            while(i<j&&pivot.key.compareTo(r[i].key)>0){
                i++;
            }
            if(i<j){
                r[j]=r[i];
                j--;
            }
        }
        r[i] = pivot;
        return i;
    }

    public void qSort(int low,int high){
        if(low<high){
            int pivotloc = Partition(low, high);
            qSort(low,pivotloc-1);
            qSort(pivotloc+1,high);
        }
    }

    public void quickSort(){
        qSort(0, this.curlen-1);
    }
    public int seqSearch(Comparable key){//顺序查找算法
        int i=0,n=length();
        while(i<n&&r[i].key.compareTo(key)!=0){
            i++;
        }
        if(i<n){
            return i;
        }else{
            return -1;
        }
    }
    public int seqSearchWithGuard(Comparable key){//带监视哨的顺序查找算法
        int i= length()-1;
        r[0].key=key;//哨兵
        while ((r[i]. key).compareTo(key) != 0){
            i--;
        }
        if(i>0){
        return i;
        } else{
        return-1;}
        }

    public int binarySearch(Comparable key){
        if(length()>0){
            int low =0,high=length()-1;//设置查找上下限
            while(low<=high){
                int mid = (low+high)/2;//取中间位置
                if(r[mid].key.compareTo(key)==0){
                    return mid;//查找成功
                }else if(r[mid].key.compareTo(key)>0){
                    high = mid-1;//前半段
                }else{
                    low=mid+1;//后半段
                }
            }
        }
        return -1;//查找失败
}
}
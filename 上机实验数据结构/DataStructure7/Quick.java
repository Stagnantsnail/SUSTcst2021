public class Quick {
    public static void quickSort(Comparable[] a){
        int lo = 0;
        int hi = a.length -1;
        quickSort(a,lo,hi);
    }

    public static void quickSort(Comparable[] a,int l,int r){
        if( l >= r) return;

        int mid = (l + r) / 2;
        int i = l - 1,j = r + 1;
        while(i < j){   // 循环结束 i==j
            do{
                i++;
            }while (greater(a[mid],a[i]));
            do{
                j--;
            }while(greater(a[j],a[mid]));
            if(i < j) wrap(a,i,j);
        }

        quickSort(a,l,j); // 递归处理左边
        quickSort(a,j+1,r); // 递归处理右边
    }

    public static boolean greater(Comparable i,Comparable j){
        return i.compareTo(j) > 0;
    }

    public static void wrap(Comparable[] a,int i,int j){
        Comparable temp = a[i];
        a[i] = a[j];
        a[j] = temp;
    }
}


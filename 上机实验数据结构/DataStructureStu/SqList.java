public class SqList implements IList {
    private Object[] listElem;
    private int len;
    public SqList(int maxsize){
        len=0;
        listElem=new Object[maxsize];
    }

    @Override
    public void clear() throws Exception {
        len=0;
    }

    @Override
    public void delete(int min, int max) throws Exception {

    }

    @Override
    public boolean isEmpty() throws Exception {
        return len==0;
    }

    @Override
    public int length() throws Exception {
        return len;
    }

    @Override
    public Object get(int i) throws Exception {
        if(i<0||i>len-1)
            throw new Exception("第"+i+"个元素不存在");
        return listElem[i];
    }

    @Override
    public void insert(int i, Object x) throws Exception {
        if(len==listElem.length)
            throw new Exception("顺序表已满");
        if(i<0||i>len)
            throw new Exception("插入位置错误");
        for (int j=len;j>i;j--)
            listElem[j]=listElem[j-1];
        listElem[i]=x;
        len++;
    }

    @Override
    public void remove(int i) throws Exception {
        if(i<0||i>len-1)
            throw new Exception("删除位置不合法");
        for(int j=i;j<len-1;j++)
            listElem[j]=listElem[j+1];
        len--;
    }

    @Override
    public int indexOf(Object x) throws Exception {
        int j=0;
        while(j<len&&!listElem[j].equals(x))
            j++;
        if(j<len)
            return j;
        else
            return -1;
    }

    @Override
    public void display() throws Exception {
        for(int j=0;j<len;j++)
            System.out.print(listElem[j]+" ");
        System.out.println();
    }
}   



// public static void main(String[] args)throws Exception{
    //     SqList list=new SqList(10);
    //     list.isEmpty();
    //     list.insert(0,1);
    //     list.insert(0,5);
    //     list.insert(0,9);
    //     list.insert(0,2);
    //     list.insert(0,8);
    //     list.length();
    //     list.isEmpty();
    //     list.get(3);
    //     list.remove(2);
    //     list.indexOf(8);
    //     list.display();
    //     list.clear();
    // }

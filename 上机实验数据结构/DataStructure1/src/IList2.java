/**
 * @author sunhang
 * @data 2022/10/4 - 19:45
 */

public interface IList2 {
    public void clear() throws Exception;//将线性表置空
    public boolean isEmpty()throws Exception;//判断线性表是否为空
    public int length()throws Exception;//返回线性表的长度
    public Object get(int i)throws Exception;//返回线性表中第i个元素
    public void insert(int i,Object x)throws Exception;//在线性表第i个位置前插入元素x
    public void remove(int i)throws Exception;//删除线性表中第i个元素
    public  int indexOf(Object x)throws Exception;//返回首次出现指定元素的位序号
    public void display()throws Exception;//输出线性表中的元素
    public void delete(int min,int max)throws Exception;
}


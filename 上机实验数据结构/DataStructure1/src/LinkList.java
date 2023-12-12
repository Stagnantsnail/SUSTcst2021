
import java.util.Scanner;

/**
 * @author lumenghao
 * @data -14:52
 */
public class LinkList implements IList{
    public Node head;
    public static void main(String[] args)throws Exception{
        LinkList l=new LinkList();
        l.create1(5);
        l.isEmpty();
        l.display();
        l.length();
        l.remove(2);
        l.indexOf(55);
        l.clear();
    }
    public LinkList(){
        head=new Node();
    }public void create1(int n)throws Exception{
        Scanner sc=new Scanner(System.in);
        for(int j=0;j<n;j++)
            insert(length(),sc.next());
            sc.close();
    }public void create2(int n)throws Exception{
        Scanner sc=new Scanner(System.in);
        for(int j=0;j<n;j++)
            insert(0,sc.next());
            sc.close();
    }  @Override
    public void clear() throws Exception {
        head.data=null;
        head.next=null;
    }

    @Override
    public boolean isEmpty() throws Exception {
        return head.next==null;
    }

    @Override
    public int length() throws Exception {
        Node p=head.next;
        int length=0;
        while(p!=null){
            p=p.next;
            length++;
        }return length;
    }

    @Override
    public Object get(int i) throws Exception {
        Node p=head.next;
        int j=0;
        while(p!=null&&j<i){
            p=p.next;
            j++;
        }if(j>i||p==null){
            throw new Exception("第"+i+"个元素不存在");
        }return p.data;
    }

    @Override
    public void insert(int i, Object x) throws Exception {
        Node p=head;
        int j=-1;
        while (p!=null&&j<i-1){
            p=p.next;
            j++;
        }if(j>i-1||p==null)
            throw new Exception("插入位置不不合法");
        Node s=new Node(x);
        s.next=p.next;
        p.next=s;
    }

    @Override
    public void remove(int i) throws Exception {
        Node p=head;
        int j=-1;
        while(p.next!=null&&j<i-1){
            p=p.next;
            j++;
        }if(j>i-1||p.next==null){
            throw new Exception("删除位置不合法");
        }p.next=p.next.next;
    }

    @Override
    public int indexOf(Object x) throws Exception {
        Node p=head.next;
        int j=0;
        while(p!=null&&!p.data.equals(x)){
            p=p.next;
            j++;
        }if(p!=null)
            return j;
        else
            return -1;
    }

    @Override
    public void display() throws Exception {
        Node node=head.next;
        while(node!=null){
            System.out.print(node.data+" ");
            node =node.next;
        }System.out.println();
    }public void delete(int min,int max)throws Exception{
        Node p=head.next;
        Node q=head.next;
        Node m= new Node(max);
        if(!q.data.equals(max))
            q=q.next;
        else
            m=q.next;
            q.next=q.next.next;
        if(!p.data.equals(min))
            p=p.next;
        else
            p.next=m;
    }
}

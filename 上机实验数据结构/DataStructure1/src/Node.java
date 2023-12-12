/**
 * @author sunhang
 * @data 2022/10/4 - 19:44
 */

public class Node {
    public Object data;
    public Node next;
    public Node(){
        this(null,null);
    }
    public Node(Object data){
        this(data,null);
    }public Node(Object data,Node next){
        this.data=data;
        this.next=next;
    }
}
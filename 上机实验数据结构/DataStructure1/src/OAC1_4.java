/**
 * @author sunhang
 * @data 2022/10/4 - 18:35
 */
public class OAC1_4 {
    public static void main(String[] args) {
        node node = new node(0, new node(3, new node(6, new node(8, null))));
        node head=new node(0,node);
        OAC1_4.delete(head,3,7);
        OAC1_4.display(head);

    }

    static void delete(node head,int min,int max){
        node temp=head;

        while (true){
            if(temp.next.num<=min){ temp=temp.next;continue;}
            if(temp.next.num<max){
                temp.next=temp.next.next;
            }else{
                break;
            }
        }
    }
    static void display( node head) {
        node node=head.next;
        while (node!=null){
            System.out.println("输出结果为"+node.num);
            node=node.next;
        }
        System.out.println();
    }
}

class node {
    int num;
    node next;

    public node(int num, node next) {
        this.num = num;
        this.next = next;
    }
}

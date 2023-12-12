public class LinkQueue implements IQueue {
    private Node front;
    private Node rear;

    //构造函数
    public LinkQueue(){
        front = rear = null;
    }
    //队列置空
    public void clear(){
        front = rear = null;
    }

    //队列判空
    public boolean isEmpty(){
        return front == null;
    }

    //队列长度
    public int length(){
        Node p = front;
        int length = 0;
        while(p != null){
            p = p.next;
            ++length;
        }
        return length;
    }

    //取队首元素
    public Object peek(){
        if(front != null){
            return front.data;
        }
        else {
            return null;
        }
    }
    //入队
    public void offer(Object x){
        Node p = new Node(x);
        if (front != null){
            rear.next = p;
            rear = p;
        }
        else {
            front = rear= p;
        }
    }

    //出队
    public Object poll(){
        if(front !=null){           //队列非空
            Node p = front;         //p指向队首
            front = front.next;     //队首出列
            if (p == rear){         //被删除是队尾结点是
                rear = null;
            }
            return p.data;          //返回队首的数据域值
        }
        else {
            return null;
        }
    }
    public void display(){

    }
}
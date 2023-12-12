public class BasicQueue implements IQueue{
    private Object[] queueElem;
    private int front;
    private int rear;
    public BasicQueue(int maxSizx){
        front = rear =0;
        queueElem = new Object[maxSizx];
    }
    public static void main(String[] args)throws Exception{
        BasicQueue queue = new BasicQueue(6);
        queue.isEmpty();
        queue.offer(21);
        queue.offer(200);
        queue.offer(107);
        queue.offer(138);
        queue.display();
        queue.poll();
        queue.peek();
        queue.clear();
        queue.isEmpty();
    }
    //清空
    public void clear(){
        front = rear =0;
    }
    //判断是否为空
    public boolean isEmpty(){
        return front == rear;
    }
    //求长度
    public int length(){
        return(rear-front+queueElem.length)%queueElem.length;
    }
    //读取队首
    public Object peek(){
        if(front==rear)
            return null;
        else
            System.out.println(queueElem[front]);
            return queueElem[front];
    }
    //入队
    public void offer(Object x)throws Exception{
        if((rear)+1%queueElem.length==front)
            throw new Exception("队列已满");
        else{
            queueElem[rear]=x;
            rear=(rear+1)%queueElem.length;
        }
    }
    //出队
    public Object poll(){
        if(front==rear)
            return null;
        else{
            Object t =queueElem[front];
            front = (front+1)%queueElem.length;
            return t;
        }
    }
    //输出所有元素
    public void display(){
        if(!isEmpty()){
            for(int i=front;i != rear;i = (i+1)%queueElem.length)
            System.out.print(queueElem[i].toString()+" ");
        }
    }
}

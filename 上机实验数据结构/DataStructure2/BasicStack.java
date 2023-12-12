public class BasicStack implements IStack{
    private Object[] stackElem;
    private int top;
    public BasicStack(int maxSizx){
        top=0;//初始化
        stackElem = new Object[maxSizx];}
    public static void main(String[] args)throws Exception{
        BasicStack stack =new  BasicStack(5);
        stack.push(10);
        stack.push(50);
        stack.push(90);
        stack.peek();
        stack.pop();
        stack.pop();
        stack.length();
        stack.isEmpty();
        stack.display();
        stack.clear();}
    //清空
    public void clear(){
        top = 0;
    }
    //判断为空
    public boolean isEmpty(){
        return top==0;
    }
    //求元素个数
    public int length(){
        return top;
    }
    //取顶
    public Object peek(){
        if(!isEmpty())
            System.out.println(stackElem[top-1]);
        else
            return null;
        return stackElem[top-1];
    }
    //入栈
    public void push(Object x)throws Exception{
        if(top==stackElem.length)
            throw new Exception("栈满");
        else
            stackElem[top++]=x;
    }
    //出栈
    public Object pop(){
        if(isEmpty())
            return null;
        else 
            return stackElem[--top];
    }
    //输出所有
    public void display(){
        for(int i =top -1;i>=0;i--)
            System.out.println(stackElem[i].toString()+"");}
}


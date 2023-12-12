public interface IQueue {
    public void clear();//将一个已经存在的队列置成空队列
    public boolean isEmpty();//判断一个队列是否为空
    public  int length();//返回队列中数据元素的个数
    public  Object peek();//读取队首元素并返回其值
    public void offer(Object x) throws Exception;//将数据元素x插入到队列中使其成为新的队尾元素
    public Object poll();//删除队首元素并返回其值
    public void display();//输出队列中所有的数据元素
}

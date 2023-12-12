import java. util. Scanner;
public class SMS extends SqList {
    //按顺序构造顺序表，其中参数maxsize指的是顺序表的最大存储空间容量
    public SMS( int maxSize, int n) throws Exception{
        super(maxSize);
        Scanner sc = new Scanner(System. in);
        for(int i=1;i<=n;i++){
            node node = new node(sc);
        insert(node);//将新的数据元素插入顺序表的表尾
            }
    }//覆盖父类的get方法，从顺序表中取出指定学号的学生信息，并返回一个node对象
        public node get(int number) throws Exception{
            for(int i= 0; i<length();i++){// 遍历顺序表
            node node =(node) super.get(i); //调用父类的get方法
            if(node.number == number)
                return node;}
        //包含指定的学号，返回该学生的信息
        throw new Exception("学号"+ number + "不存在");//抛出异常
        }
        //重载了父类insert方法，在顺序表的表尾插入一个学生信息
        public void insert(node node) throws Exception{
        super. insert(this.length(),node);}
        //覆盖父类的remove方法
        public void remove( int number) throws Exception {
        for(int i= 0; i< length();i++){//遍历顺序表
        node node =(node)super.get(i);//取出第i项
        if (node. number == number){
            super.remove(i);
        return;}
        }
        //去除第 i项
        //调用父类的insert方法
        //遍历顺序表
        throw new Exception("学号"+ number + "不存在");//抛出异常
        }
        //重载父类display(）方法，输出顺序表中的所有数据元素
        public void display() throws Exception{
        for(int i=0; i< length();i++){
        try{
        node node =(node) super. get(i);
        displayNode(node);
            } catch(Exception e){}
            }
        }
    //输出一个数据元素的信息
    public void displayNode(node node){
        System.out.println("学号："+ node.number +"姓名："+ node. name+"性别："+ node.sex+"考试成绩："+ node.soc);
        //设定最大存储空间容量
        //主函数，用于功能调试
    }
        public static void main(String[ ] args) throws Exception{
            int maxSize=1000;
            Scanner sc = new Scanner(System.in);
            System.out.println("请输人学生的总数：");
            int n = sc. nextInt();
            System.out.println("请按学号、姓名、性别、考试成绩的顺序输人学生信息：");
            SMS L = new SMS(maxSize, n);//建立顺序表
            L.display();
            System.out.println("请输人需要查询学生的学号：");
            L. displayNode(L. get(sc.nextInt()));
            //取出成功，则输出该学生的信息
            System.out.println("请输入需要删除学生的学号：");//输出
            L. remove(sc.nextInt());
            //删除指定学号的项
            System.out.println("删除成功！");
            L.display();
            System. out.println("请输入需要增加的学生信息：");//输人
            L. insert(new node(sc));
            //在顺序表插入指定的项
            L.display();
            //输出
        }
}
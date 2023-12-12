import java.util.Scanner;

public class node{
    public int number;//学号
    public String name;// 姓名
    public String sex;// 性别
    public double soc;//成绩
    public node(){
    this(0, null, null, 0.0);}
    //无参数时的构造函数
    //有参数时的构造函数
    public node( int number, String name, String sex, double soc) {
        this.number = number;
        this.name = name;
        this.sex = sex;
        this.soc = soc;
    }
    public node(Scanner sc){
    this(sc.nextInt(),sc.next(),sc.next(),sc.nextDouble());
    }
}//学生成绩信息结点类描述结束
import java.text.DecimalFormat;
import java.util.GregorianCalendar;
import java.util.Scanner;

public class barber {
    private BasicStack S = new BasicStack(100);//顺序栈存储理发店内顾客信息
    private BasicQueue Q = new BasicQueue(8);//链队列存放等待的顾客信息
    private double fee = 2;//费用信息
    public final static int fin = 0;//标记理发结束
    public final static int bar = 1;//标记到达
    public class MEM{
        public int state;
        public GregorianCalendar arrt;//到达时间
        public GregorianCalendar dept;//离开时间
        public String lic;//人员编号
    }
    public void manag(String lic,String action)throws Exception{
        if("arr".equals(action)){ //到达
            MEM info = new MEM();
            info.lic = lic;
            if(S.length()<100){//未满客
                info.arrt=(GregorianCalendar)GregorianCalendar.getInstance();//初始化时间
                info.state=bar;
                S.push(info);
                System.out.println(info.lic+"在理发店第"+S.length()+"个位置");
            }else{//为已满
                Q.offer(info);
                System.out.println(info.lic+"需要等待"+S.length()+"个人");
            }
        }else if("de".equals(action)){
            MEM info =null;
            int location = 0;
            BasicStack S2 =new BasicStack(S.length());
        //构造一个新栈用于存放客人离开
        for(int i = S. length();i>0;i--){
            info =(MEM) S. pop();
            if(info.lic.equals(lic)){ //将离开的人
            info.dept = (GregorianCalendar) GregorianCalendar. getInstance();//当前时间来初始化离开时间
            info.state = fin;
            location=i;    
            break;}
            else
            S2.push(info);
        }
        while(!S2.isEmpty())
        S. push(S2.pop());
        if(location!=0){
            double time =(info. dept.getTimeInMillis()- info.arrt.getTimeInMillis())/(1000 *60);
            DecimalFormat df = new DecimalFormat("0. 0"); // 对 double 进行格式化，保留两位有效小数
            System. out.println(info.lic +"停放："+ df. format(time)+"分钟，费用为："+ df.format(time * fee));}//输出
            if(!Q.isEmpty()){
            info =(MEM) Q.poll();//等待的第一个人开始理发
            info.arrt = (GregorianCalendar) GregorianCalendar
            .getInstance();
            info. state= bar;
            S. push(info);
                }
        }
    }
    public static void main(String[] args)throws Exception {
        barber pm = new barber();
        for(int i =1;i<=5;i++)
        pm.manag(String.valueOf(i), "arrive");
        Scanner sc=new Scanner(System.in);
        System.out.println("请输入编号");
        String lic = sc.next();
        System.out.println("arr or de");
        String action = sc.next();
        pm.manag(lic, action);
        sc.close();
    }
}

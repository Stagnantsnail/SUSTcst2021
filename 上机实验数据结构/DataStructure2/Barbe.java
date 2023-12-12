import java.util.Scanner;
public class Barbe {
    private BasicStack S = new BasicStack(12);
    private BasicQueue L = new BasicQueue(1);
    public final static int leave = 0;
    public final static int arrive = 1;
    public class customerInfor{
        public int state;
        public String number;
    }
    public void shop(String number, String action) throws Exception {
        if ("arrive".equals(action)) {
            customerInfor info = new customerInfor();
            info.number = number;
            if (S.length() < 5) {
                info.state = arrive;
                S.push(info);
                System.out.println(info.number + "顾客在店里第" + S.length() + "位");
            } else {
                L.offer(info);
                System.out.println(info.number + "顾客在店外第" + L.length() + "位");
            }
        }
        else if("leave".equals(action)){
            customerInfor info = null;
            int location = 0;
            BasicStack S2 = new BasicStack(S.length());
            for(int i = S.length();i>0;i--){
                info = (customerInfor) S.pop();
                if(info.number.equals(number)){
                    info.state = leave;
                    location = i;
                    break;
                }
                else
                    S2.push(info);
            }
            while(!S2.isEmpty())
                S.push(S2.pop());
            if(location != 0 ){
                System.out.println(info.number);
            }
            if(!L.isEmpty()){
                info = (customerInfor)L.poll();
                info.state = arrive;
                S.push(info);
            }
        }
    }

    public static void main(String[] args) throws Exception{
        Barbe c= new Barbe();
        for(int i = 1;i<=5;i++)
            c.shop(String.valueOf(i),"arrive");
        Scanner sc=new Scanner(System.in);
        System.out.println("请输入顾客号");
        String number = sc.next();
        System.out.println("arrive or leave?");
        String action=sc.next();
        c.shop(number,action);
        sc.close();
    }
}

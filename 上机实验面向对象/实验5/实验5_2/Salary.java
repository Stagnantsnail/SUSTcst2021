package java0402.java5_2;

/**
 * @author sunhang
 */
public class Salary {
    public static void main(String[] args) {
        Manager sun=new Manager();
        sun.getName("sun");
        sun.getPosition("manager");
        sun.ComputeSalary();
        Salesman li=new Salesman();
        li.getName("li");
        li.getPosition("salesman");
        li.ComputeSalary();
        Worker wang=new Worker();
        wang.getName("wang");
        wang.getPosition("worker");
        wang.ComputeSalary();
    }
}

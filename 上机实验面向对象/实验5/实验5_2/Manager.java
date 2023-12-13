package java0402.java5_2;

/**
 * @author sunhang
 */
public class Manager extends Employee{
    public void ComputeSalary() {
        super.ComputeSalary();
        basic_salary=9000;
        commission_salary=0;
        System.out.println(name+"'s salary is "+basic_salary);
    }
}


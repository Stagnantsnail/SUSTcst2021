package java0402.java5_2;

/**
 * @author sunhang
 */
public class Salesman extends Employee{
    public void ComputeSalary() {
        super.ComputeSalary();
        basic_salary=4000;
        commission_salary=2000;
        total_salary=basic_salary+commission_salary;
        System.out.println(name+"'s salary is "+total_salary);
    }
}
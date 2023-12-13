package java0402.java5_2;

/**
 * @author sunhang
 */
public class Worker extends Employee{
    @Override
    public void ComputeSalary() {
        super.ComputeSalary();
        work_day=25;
        daily_wage=120;
        total_salary=work_day*daily_wage;
        System.out.println(name+"'s salary is "+total_salary);
    }
}
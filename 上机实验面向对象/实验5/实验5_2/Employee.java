package java0402.java5_2;

/**
 * @author sunhang
 */
public class Employee {
    protected String name;
    protected String position;
    protected int total_salary;
    protected int basic_salary;
    protected int commission_salary;
    protected int work_day;
    protected int daily_wage;

    public void getName(String name) {
        this.name = name;
    }

    public void getPosition(String position) {
        this.position = position;
    }

    public void ComputeSalary(){
        total_salary=basic_salary+commission_salary;
    }
}



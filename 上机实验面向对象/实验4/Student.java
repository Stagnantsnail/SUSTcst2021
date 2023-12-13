package java0331;

/**
 * @author sunhang
 * @data 2022/3/31 - 12:34
 */
public class Student {
    private String student_number;
    private int class_number;
    private String name;
    private String sex;
    private int age;

    public void setStudent_number(String student_number){
        this.student_number = student_number;
    }

    public  String getStudent_number(){
        return student_number;
    }

    public void setClass_number(int class_number){
        this.class_number  = class_number;
    }

    public int getClass_number(){
        return class_number;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getName() {
        return name;
    }

    public void setSex(String sex) {
        this.sex = sex;
    }

    public String getSex() {
        return sex;
    }

    public void setAge(int age) {
        this.age = age;
    }

    public int getAge() {
        return age;
    }

    public String toString(){
        return "student number:"+student_number+",class number:"+class_number+",name:"+name+",sex:"+sex+",age:"+age;
    }
    public static void main (String args[]){
        Student sun = new Student();
        sun.setStudent_number("21200107138");
        sun.setClass_number(2111);
        sun.setName("sunhang");
        sun.setSex("male");
        sun.setAge(22);
        System.out.println(sun);

    }
}

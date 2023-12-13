package java0402.java5_1;

/**
 * @author sunhang
 */
public class Undergraduate extends Student{
    public Undergraduate(String student_name,Integer ach1,Integer ach2,Integer ach3){
        super(student_name, ach1, ach2, ach3);
    }
    public boolean isPass(){
        Integer ave=(ach1+ach2+ach3);
        if (ave>=60){
            return true;}
        return false;
    }
}

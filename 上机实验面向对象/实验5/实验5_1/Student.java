package java0402.java5_1;

/**
 * @author sunhang
 */
public abstract class Student {
    protected String student_name;
    protected Integer ach1;
    protected Integer ach2;
    protected Integer ach3;
        public String getStudent_name(){
            return student_name;
        }
        public Student(String student_name,Integer ach1,Integer ach2,Integer ach3){
            this.student_name=student_name;
            this.ach1=ach1;
            this.ach2=ach2;
            this.ach3=ach3;

        }
}

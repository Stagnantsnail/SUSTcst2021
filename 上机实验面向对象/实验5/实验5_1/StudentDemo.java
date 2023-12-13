package java0402.java5_1;

/**
 * @author sunhang
 */
public class StudentDemo {
    public static void main(String[] args) {
        Undergraduate sun = new Undergraduate("sun", 89, 90, 100);
        Graduate hang = new Graduate("hang", 89, 90, 100);
        if (sun.isPass()) {
            System.out.println("Pass");
        } else {
            System.out.println("Fail");
        }
        if (hang.isPass()) {
            System.out.println("Pass");
        } else {
            System.out.println("Fail");
        }
    }
}

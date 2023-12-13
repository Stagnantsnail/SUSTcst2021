package java0526;

/**
 * @author sunhang
 * @data 0526 - 11:02
 */
public class JavaExample11_1a{
    public static void main(String[] args) {
        JavaExample11_1b runnable =new JavaExample11_1b(10,20);
        Thread thread =new Thread(runnable);
        thread.start();
    }
    }


package java0428;

import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.OutputStream;

/**
 * @author sunhang
 */
public class outputfile {
    public static void main(String[] args) {
        try {
            OutputStream sh = new FileOutputStream("E:/testoutfile.txt");
            String str = "sunhang";
            sh.write(str.getBytes());
            sh.close();
        } catch (FileNotFoundException e) {
            e.printStackTrace();
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}

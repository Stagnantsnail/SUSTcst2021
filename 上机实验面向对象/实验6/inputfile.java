package java0428;

import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InputStream;

/**
 * @author sunhang
 */
public class inputfile {
    public static void main(String[] args) {
        try {
            InputStream is = new FileInputStream("E:/testinfile.txt");
            while (true){
                int data = is.read();
                if(data==-1){
                    break;
                }
                System.out.print((char)data);
            }
        } catch (FileNotFoundException e) {
            e.printStackTrace();
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}

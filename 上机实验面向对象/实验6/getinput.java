package java0428;

import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.OutputStream;
import java.util.Scanner;

/**
 * @author sunhang
 */
public class getinput {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String inputword = sc.nextLine();
        try {
            OutputStream sh = new FileOutputStream("E:/outfile.txt");
            String str = inputword;
            sh.write(str.getBytes());
            sh.close();
        } catch (FileNotFoundException e) {
            e.printStackTrace();
        } catch (IOException e) {
            e.printStackTrace();
        }

    }
}

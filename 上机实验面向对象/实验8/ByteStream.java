package java0512;

import java.io.*;

/**
 * @author sunhang
 * @data - 10:18
 */
public class ByteStream {
    public static void main(String[] args) {
        try {
            try (Writer writer = new FileWriter("E:/output.txt")) {
                try {
                    writer.write("sunhang138");
                } catch (IOException e) {
                    e.printStackTrace();
                }
                try {
                    writer.close();
                } catch (IOException e) {
                    e.printStackTrace();
                }
            }
        } catch (IOException e) {
            e.printStackTrace();
        }

        Reader reader= null;
        try {
            reader = new FileReader("E:/output.txt");
        } catch (FileNotFoundException e) {
            e.printStackTrace();
        }
        char[] chars = new char[2];
        int len =-1;
        while (true){
            try {
                if (!((len = reader.read(chars))!=-1)) break;
            } catch (IOException e) {
                e.printStackTrace();
            }
            System.out.print(new String(chars,0,len));
        }

}
}

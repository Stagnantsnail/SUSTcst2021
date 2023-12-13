package java0512;

import java.io.*;

/**
 * @author sunhang
 * @data - 10:18
 */
public class CharacterStream {
    public static void main(String[] args) throws Exception{
        try (OutputStream sh = new FileOutputStream("E:/character.txt")) {
            String str = "sunhang138";
            sh.write(str.getBytes());
            sh.close();
        }
        FileInputStream fis = null;
        try {
            fis = new FileInputStream(new File("E:/character.txt"));
        } catch (FileNotFoundException e) {
            e.printStackTrace();
        }
        byte[] bytes=new byte[2];
        int len = -1;
        while (true){
            try {
                if (((len=fis.read(bytes))!=-1)) {
                    System.out.print(new String(bytes,0 ,len));
                }
            } catch (IOException e) {
                e.printStackTrace();
            }
        }

    }
}

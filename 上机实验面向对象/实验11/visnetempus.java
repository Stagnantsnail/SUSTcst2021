package java0526;
import javax.swing.*;
import java.text.SimpleDateFormat;
import java.util.Date;
/**
 * @author sunhang
 * @data 5.29 - 9:51
 */
public class visnetempus extends JFrame implements Runnable {
    @Override
    public void run() {
        int i =1;
        JFrame frame=new JFrame("time");
        JPanel jPanel=new JPanel();
        while (true){
            Date date=new Date();
            SimpleDateFormat format=new SimpleDateFormat("yyyy-MM-dd HH:mm");
            String time=format.format(date);
            i+=1;
            try{
                try {
                    Thread.sleep(1000);
                } catch (InterruptedException e) {
                    e.printStackTrace();
                }
            } catch (Exception e) {
                e.printStackTrace();
            }
            JTextField textField=new JTextField();
            textField.setText(time);
            jPanel.add(textField);
            frame.add(jPanel);
            frame.setBounds(100,100,100,100);
            frame.setVisible(true);
            frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
            if(i>1000)break;
        }
}

    public static void main(String[] args) {
        visnetempus runnable=new visnetempus();
        Thread thread=new Thread(runnable);
        thread.start();
    }
}

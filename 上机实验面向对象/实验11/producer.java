package java0526;

import java.util.Queue;

/**
 * @author sunhang
 * @data 5.29 - 11:34
 */
public class producer extends Thread{
    private final Queue<Integer> buffer;
    public producer(Queue<Integer>data){
        super("PRODUCER");
        this.buffer=data;
    }
    public void run(){
        int i =0;
        while (true){
            synchronized (buffer){
                if(buffer.size()>100){
                    try{
                        buffer.wait();
                    } catch (InterruptedException e) {
                        e.printStackTrace();
                    }
                }
                System.out.println(getName()+"produced"+i);
                buffer.add(i);
                i++;
                buffer.notify();

            }
        }
    }
}

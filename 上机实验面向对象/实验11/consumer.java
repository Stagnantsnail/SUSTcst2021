package java0526;

import java.util.Queue;

/**
 * @author sunhang
 * @data 5.29 - 11:21
 */
public class consumer extends Thread{
    private final Queue<Integer> buffer;
    public consumer(Queue<Integer>data){
        super("CONSUMER");
        this.buffer=data;
    }
    public void run(){
        while (true){
            synchronized (buffer){
                if(buffer.size()!=0){
                    int data=buffer.poll();
                    System.out.println(getName()+"can consume"+data);
                    buffer.notify();
                }else {
                    try {
                        buffer.wait();
                    }catch (InterruptedException e){
                        e.printStackTrace();
                    }
                }
            }
        }
    }
}

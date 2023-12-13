package java0526;

import java.util.LinkedList;
import java.util.Queue;

/**
 * @author sunhang
 * @data 0526 - 11:02
 */
public class JavaCoding11_2 {
    public static void main(String[] args) {
        Queue<Integer> data = new LinkedList<>();
        producer producer=new producer(data);
        consumer consumer=new consumer(data);
        producer.start();
        consumer.start();

    }
}

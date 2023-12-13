package java0526;

/**
 * @author sunhang
 * @data 0526 - 11:02
 */
public class JavaExample11_1b implements Runnable {
    private int start,end;
    public JavaExample11_1b (int start,int end){
        this.start=start;
        this.end=end;

    }
    @Override
    public void run() {

 for (int i=start; i <= end; i++) {
            for (int j = 2; j <= Math.sqrt(i); j++) {
                start = 0;
                if ((i % j == 0) && (i != j)) {
                    j++;
                } else {
                    start = 1;
                }
            }
            if (start == 1) {
                System.out.print(i + " ");
            }
        }
    }
}


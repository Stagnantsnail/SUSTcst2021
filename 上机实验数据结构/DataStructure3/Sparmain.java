public class Sparmain {
    public static void main(String[] args) {
        int m[][] = {{1,2,3,0,0,0},{3,2,1,0,0,0}};
        SparsMatrix sm = new SparsMatrix(m);
        sm.printMatrix();
    }
}

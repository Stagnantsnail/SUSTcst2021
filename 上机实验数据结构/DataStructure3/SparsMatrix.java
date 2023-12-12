public class SparsMatrix {
    public TripleNode data[];
    public int rows;
    public int cols;
    public int nums;
    public SparsMatrix(int maxSize){
        data = new TripleNode[maxSize];
        for(int i=0;i<data.length;i++){
            data[i]=new TripleNode();
        }
        rows = 0;
        cols = 0;
        nums = 0;
    }
    public void printMatrix(){
        int i;
        System.out.println("稀疏矩阵的三元存储结构：");
        System.out.println(" 行数:"+rows+"列数："+cols+"非零元数目："+nums);
        System.out.println("行下标 列下标 元素值");
        for(i=0;i<nums;i++){
            System.out.println(data[i].row+"\t"+data[i].column+"\t"+data[i].value);
        }
    }

public SparsMatrix(int mat[][]){
    int i,j,k=0,count=0;
    rows = mat.length;//
    cols = mat[0].length;
    for(i=0;i<mat. length;i++){
        for(j=0;j<mat[i].length; j++){
            if(mat[i][j]!=0){
        count++;}}}
    nums=count;
    data= new TripleNode[ nums];
    for(i=0;i<mat.length;i++){
    for(j=0;j<mat[i]. length;j++){
    if(mat[i][j]!=0){
    data[k]= new TripleNode(i, j,mat[i][j]);//建立三元组
    k++;
    }}
}}
}
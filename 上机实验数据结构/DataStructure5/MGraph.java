import java.util.Scanner;
public class MGraph implements IGraph{
    public final static int INFINITY= Integer. MAX_VALUE;
    private GraphKind kind;//图的种类标志
    private int vexNum,arcNum;//图的当前顶点数和边数
    private Object[] vexs;//顶点
    private int[][] arcs;//邻接矩阵
    public MGraph(){
    this(null, 0, 0, null,null);
}
public MGraph( GraphKind kind, int vexMum, int arcNum, Object[ ] vexs, int[][ ] arcs){
this.kind= kind;
this.vexNum = vexNum;
this.arcNum = arcNum;
this.vexs =vexs;
this.arcs = arcs;}

public void createGraph(){//创建图
    Scanner sc = new Scanner(System.in);
    System.out.println("请输入图的类型");
    GraphKind kind = GraphKind.valueOf(sc.next());
    switch(kind){
        case UDG:
            createUDG();
            return;
        case DG:
            createDG();
            return;
        case UDN:
            createUDN();
            return;
        case DN:
            createDN();
            return;
    }
}
private void createUDG() {//创建无向图

}

private void createDG(){//创建有向图
};

private void createUDN(){//创建无向网
    Scanner sc = new Scanner(System. in);
    System.out.println("请分别输人图的顶点数、图的边数：");
    vexNum = sc.nextInt();
    arcNum = sc.nextInt();
    vexs = new Object[ vexNum];
    System. out.println("请分别输人图的各个顶点：");
    for(int v= 0;v< vexNum;v++)//构造顶点向量
    vexs[v] =sc.next();
    arcs = new int[ vexNum][ vexNum];
    for(int v= 0;v< vexNum; v++)//初始化
        for(int u = 0; u< vexNum; u++)
    arcs[v][u] = INFINITY;
    System. out.println("请输入各个边的两个顶点及其权值：");
    for(int k= 0; k<arcNum; k++){
    int v = locateVex(sc. next());
    int u = locateVex(sc.next());
    arcs[v][u] = arcs[u][v] = sc.nextInt();}
}

private void createDN(){//创建有向网
    Scanner sc = new Scanner(System. in);
    System. out.println("请分别输人图的顶点数、图的边数：");
    vexNum = sc.nextInt();
    arcNum = sc.nextInt();
    vexs = new Object[ vexNum];
    System. out.println("请分别输人图的各个顶点：");
    for(int v= 0;v < vexNum; v++)//构造顶点向量
        vexs[v]= sc.next();
    arcs = new int[vexNum][vexNum];
    for(int v= 0;v< vexNum;v++)//初始化邻接矩阵
        for(int u = 0; u< vexNum; u++)
    arcs[v][u] = INFINITY;
    System. out.println("请输人各个边的两个顶点及其权值：");
    for(int k = 0; k < arcNum; k++){
        int v = locateVex(sc.next());
        int u = locateVex(sc.next());
        arcs[v][u] = sc. nextInt();}
}

public int getVexNum(){//返回顶点数
return vexNum;}

public int getArcNum(){//返回边数
return arcNum;
}
public int locateVex(Object vex){//给定顶点的值vex，返回其在图中的位置，如果图中不包含此顶点，则返回-1
    for(int v =0;v<vexNum;v++)
        if(vexs[v].equals(vex))
            return v;
    return -1;
}

public Object getVex(int v) throws Exception{
    if(v<0&&v>=vexNum)
        throw new Exception("第"+v+"个顶点不存在");
    return vexs[v];
}
@Override
public int firstAdjVex(int v) throws Exception{
    if(v<0&&v>=vexNum)
        throw new Exception("第"+v+"个顶点不存在");
    for(int j=0;j<vexNum;j++)
        if(arcs[v][j]!=0&&arcs[v][j]<INFINITY)
        return j;
    return -1;
}
@Override
public int nextAdjVex(int v, int w) throws Exception{
    if(v<0&&v>=vexNum)
        throw new Exception("第"+v+"个顶点不存在");
    for(int j =w+1;j<vexNum;j++)
    if(arcs[v][j]!=0&&arcs[v][j]<INFINITY)
        return j;
    return -1;
}
}

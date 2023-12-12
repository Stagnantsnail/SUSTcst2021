import java.util.Scanner;

public class ALGraph implements IGraph{
    private GraphKind kind;
    private int vexNum,arcNum;
    private VNode[] vexs;
    public ALGraph(){
    this(null, 0, 0, null);
    }
    public ALGraph(GraphKind kind, int vexNum, int arcNum, VNode[ ] vexs){
    this.kind=kind;
    this. vexNum = vexNum;this.arcNum = arcNum;
    this.vexs=vexs;
    }
    //创建图
    public void createGraph(){
        try (Scanner sc = new Scanner(System. in)) {
            System. out.println("请输入图的类型：");
            GraphKind kind = GraphKind. valueOf(sc.next());
            switch(kind){
            case DG:
                createDG();//构造有向图
                return;
            case UDG:
                createUDG();//构造无向图
                return;
            case DN:
                createDN();//构造有向网
                return;
            case UDN:
                createUDN();//构造无向网
                return;}
        }
    }
    private void createUDG(){//创建无向图
    }
    private void createDG(){//创建有向图
    }
    private void createUDN(){//创建无向网
        Scanner sc = new Scanner(System. in);
        System. out. println("请分别输入图的顶点数、图的边数：");
        vexNum = sc.nextInt();
        arcNum = sc.nextInt();
        vexs = new VNode[ vexNum];
        System. out.println("请分别输入图的各顶点：");
        for(int v= 0;v< vexNum; v++)
        vexs[v] = new VNode(sc.next());
        //构造顶点向量
        System. out.println("请输入各边的顶点及其权值：");
        for (int k= 0;k<arcNum; k++){
        int v = locateVex(sc.next());//弧尾
        int u= locateVex(sc.next());// 弧头
        int value = sc.nextInt();
        addArc(v, u, value);
        addArc(u, v, value);
        }
    }
    private void createDN(){//创建有向网
        Scanner sc = new Scanner(System.in);
        System.out.println("请分别输入图的顶点数、图的边数：");
        vexNum = sc.nextInt();
        arcNum = sc.nextInt();
        vexs = new VNode[vexNum];
        System.out.println("请分别输入图的各顶点：");
        for(int v= 0;v<vexNum;v++)//构造顶点向量
        vexs[v] = new VNode(sc.next());
            System. out.println("请输入各边的顶点及其权值：");
    for(int k= 0;k<arcNum;k++){
    int v= locateVex(sc. next());//弧尾
    int u = locateVex(sc. next());//弧头
    int value = sc.nextInt();
    addArc(v, u, value);
    }}
    
    public void addArc(int v, int u, int value){//在位置为v、u的顶点之间，添加一条弧，其权值为value
        ArcNode arc = new ArcNode(u,value);
        arc.nextArc = vexs[v].firstArc;
        vexs[v].firstArc =arc;
    }

    public int getVexNum(){//返回顶点数
    return vexNum;
    }
    public int getArcNum(){//返回边数
    return arcNum;}
    //给定顶点的值 vex,返回其在图中的位置，若图中不包含此顶点，则返回-1
    public int locateVex(Object vex){
    for (int v= 0; v< vexNum;v++)
    if (vexs[v].data.equals(vex))
        return v;
    return -1;
    }
    public VNode[ ] getVexs(){
    return vexs;
    }
    public GraphKind getKind(){
    return kind;}
    public Object getVex(int v) throws Exception{//返回v表示结点的值,0≤v<vexnum
    if (v<0 &&v>= vexNum)
    throw new Exception("第"+v+"个顶点不存在");
    return vexs[v].getData();
    }
    public int firstAdjVex(int v) throws Exception{
        if(v<0&&v>= vexNum)
            throw new Exception("第"+v+"个顶点不存在");
        VNode vex = vexs[v];
        if(vex.firstArc!=null)
            return vex.firstArc.adjVex;
        else
            return -1;
    }
    @Override
	public int nextAdjVex(int v, int w) throws Exception {
		if (v < 0 && v >= vexNum)
			throw new Exception("第" + v + "个顶点不存在!");
		VNode vex = vexs[v];
		ArcNode arcvw = null;
		for (ArcNode arc = vex.firstArc; arc != null; arc = arc.nextArc)
			if (arc.adjVex == w) {
				arcvw = arc;
				break;
			}
		if (arcvw != null && arcvw.nextArc != null)
			return arcvw.nextArc.adjVex;
		else
			return -1;
	}
}

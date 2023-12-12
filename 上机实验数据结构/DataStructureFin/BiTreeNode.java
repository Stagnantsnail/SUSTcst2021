public class BiTreeNode{
    public Object data;
    public BiTreeNode lchild, rchild;
    public BiTreeNode(){//空节点
        this(null);
    }
    public BiTreeNode(Object data){
        this(data,null,null);
    }
    public BiTreeNode(Object data,BiTreeNode lchild,BiTreeNode rchild){//构造子域不为空的二叉树
        this.data=data;
        this.lchild=lchild;
        this.rchild=rchild;
    }
}
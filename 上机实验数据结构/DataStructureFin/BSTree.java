public class BSTree {
    public BiTreeNode root;
    public BSTree(){
        root = null;
    }
    public void inOrderTraverse(BiTreeNode p){
        if(p!=null){
            inOrderTraverse(p.lchild);
            System.out.println(((RecordNode)p.data).toString()+"");
            inOrderTraverse(p.rchild);
        }
    }
    public Object searchBST(Comparable key){
        if(key==null||!(key instanceof Comparable)){
            return null;
        }
        return searchBST(root,key);
    }
    //二叉排序树查找的递归算法
    //查找key结点，成功返回结点值，否则返回null
    private Object searchBST(BiTreeNode p,Comparable key){
        if(p!=null){
            if(key.compareTo(((RecordNode)p.data).key)==0)//查找成功
            {
                return p.data;
            }
            if(key.compareTo(((RecordNode)p.data).key)<0){
                return searchBST(p.lchild, key);
            }else{
                return searchBST(p.rchild, key);
            }
        }
        return null;
    }
    public boolean insertBST(Comparable key,Object theElement){
        if(key == null||!(key instanceof Comparable)){
            return false;
        }
        if(root==null) {
        root= new BiTreeNode(new RecordNode(key,theElement));//建立根结点
        return true;
        }
        return insertBST(root, key,theElement);
        }
        //将关键字值为key，数据元素为theElement的结点插入到以p为根的二叉排序树中的递归算法
    
    
        private boolean insertBST(BiTreeNode p,Comparable key, Object theElement) {
        if( key. compareTo((( RecordNode)p. data). key) == 0) {
            return false;//不插入关键字值重复的结点
        }
        if(key. compareTo( (( RecordNode) p. data) . key) <0) {
            if(p. lchild == null) {//若p的左子树为空
                p.lchild= new BiTreeNode(new RecordNode(key, theElement));//建立叶子结点作为p的左孩子
            return true;
        }else{//若p的左子树非空
            return insertBST(p. lchild, key,theElement);//插入到p的左子树中
        }
        }else if(p. rchild == null) {//若p的右子树为空
            p. rchild= new BiTreeNode(new RecordNode(key, theElement));//建立叶子结点作为p的右孩子
        return true;
            }else{//若p的右子树非空
                return insertBST(p. rchild, key, theElement);//插入到p的右子树中
            }
        }
}

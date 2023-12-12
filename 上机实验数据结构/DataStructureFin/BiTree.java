public class BiTree {
    public BiTreeNode root;
    public BiTree(){//构造一课空树
        this.root=null;
    }
    public BiTree(BiTreeNode root){//构造一棵树
        this.root=root;
    }
    //先根遍历和中根遍历序列创建一颗二叉树
    public BiTree(String preOrder,String inOrder,int preIndex,int inIndex,int count){
        if(count>0){
            char r = preOrder.charAt(preIndex);
            int i = 0;
            for(;i<count;i++)
                if(r==inOrder.charAt(i+inIndex))
                    break;
            root = new BiTreeNode(r);
            root.lchild = new BiTree(preOrder,inOrder,preIndex+1,inIndex,i).root;//左子树
            root.rchild = new BiTree(preOrder, inOrder, preIndex+i+1, inIndex+i+1, count-i-1).root;//右子树
        }
    }

    public void preRootTraverse(BiTreeNode T){//先根遍历递归算法
        if(T!= null){
            System.out.print(T.data);
            preRootTraverse(T.lchild);
            preRootTraverse(T.rchild);
        }
    }

    public void inRootTraverse(BiTreeNode T){//中根遍历递归
        if(T!=null){
            inRootTraverse(T.lchild);
            System.out.print(T.data);
            inRootTraverse(T.rchild);
        }
    }

    public void postRootTraverse(BiTreeNode T){//后根遍历递归
        if(T!=null){
            postRootTraverse(T.lchild);
            postRootTraverse(T.rchild);
            System.out.print(T.data);
        }
    }

    public int getDeph1(BiTreeNode T){//求二叉树深度
        if(T==null)
            return 0;
        else if(T.lchild==null&&T.rchild==null)
            return 1;
        else
            return 1+(getDeph1(T.lchild)>getDeph1(T.rchild)?getDeph1(T.lchild):getDeph1(T.rchild));
    }

    public int countNode1(BiTreeNode T){//求节点个数
        if(T==null)
            return 0;
        else
            return countNode1(T.lchild)+countNode1(T.rchild)+1;
    }
    
    public void levelTraverse(){//层次遍历操作实现非递归算法
        BiTreeNode T = root;
        if(T!= null){
            LinkQueue L =new LinkQueue();
            L.offer(T);
            while(!L.isEmpty()){
                T=(BiTreeNode)L.poll();
                System.out.print(T.data);
                if(T.lchild!=null)
                    L.offer(T.lchild);
                if(T.rchild!=null)
                    L.offer(T.rchild);
            }
        }
    }

    
}

public class DebugBiTree {
    public BiTree creacBiTree(){
    BiTreeNode d = new BiTreeNode('D');
    BiTreeNode g = new BiTreeNode('G');
    BiTreeNode h = new BiTreeNode('H');
    BiTreeNode e = new BiTreeNode('E',g,null);
    BiTreeNode b = new BiTreeNode('B',d,e);
    BiTreeNode f = new BiTreeNode('F',null,h);
    BiTreeNode c = new BiTreeNode('C',f,null);
    BiTreeNode a = new BiTreeNode('A',b,c);
    return new BiTree(a);
    }
    public static void main(String[] args) {
        DebugBiTree debugBiTree = new DebugBiTree();
        BiTree biTree = debugBiTree.creacBiTree();
        BiTreeNode root = biTree.root;
        System.out.print("递归先根遍历为：");
        biTree.preRootTraverse(root);
        System.out.println();
        System.out.print("递归中根遍历为：");
        biTree.inRootTraverse(root);
        System.out.println();
        System.out.print("递归后根遍历为");
        biTree.postRootTraverse(root);
        System.out.println();
        System.out.print("层次遍历为：");
        biTree.levelTraverse();
        System.out.println();
        System.out.println("树的深度为："+biTree.getDeph1(root));
        System.out.println("叶子结点数目为"+biTree.countNode1(root));
    }
}

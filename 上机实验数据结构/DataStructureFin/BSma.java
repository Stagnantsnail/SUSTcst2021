public class BSma {
    public static void main(String args[]) {
        BSTree bstree = new BSTree();
        int[]k ={21,20, 01,07,1,3,8};//关键字数组
        String[] item = {"S", "U", "N", "H", "A", "N","G"};//数据元素
        KeyType[] key= new KeyType[k. length];//关键字数组
        ElementType[] elem = new ElementType[k. length];//记录数据数组
        System. out. println("原序列:");
        for(int i = 0; i<k. length; i++) {
            key[i] = new KeyType(k[i]);//创建关键字对象
            elem[i] = new ElementType(item[i]);//创建记录数据对象
            if(bstree.insertBST(key[i], elem[i])){//若插入对象成功
                System.out.print( "[" + key[i] + "," + elem[i] + "]");
            }
        }
        System.out. println("\n中序遍历二叉排序树:");
        bstree.inOrderTraverse(bstree. root);
        System.out. println();
        KeyType keyvalue = new KeyType();
        keyvalue.key=8;
        RecordNode found = (RecordNode) bstree. searchBST(keyvalue);
        if(found!= null) {
            System.out.println("查找关键码:"+ keyvalue +",成功!对应字母为:" + found.element);
        }else {
            System.out.println("查找关键码: " + keyvalue +",失败!");
        }
        keyvalue.key=38;
        found=(RecordNode) bstree. searchBST(keyvalue);
        if(found!= null){
            System.out.println("查找关键码:"+ keyvalue +",成功!对应祖母为:"+ found.element);
        }else {
            System.out.println("查找关键码: " + keyvalue +",失败!");
        }
    }
}
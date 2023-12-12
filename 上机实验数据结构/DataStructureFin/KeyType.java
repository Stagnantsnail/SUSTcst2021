public class KeyType implements Comparable<KeyType>{
    public int key;//关键字
    public KeyType(){
    }
    public KeyType(int key){
        this.key = key;
    }
    @Override
    public String toString(){//覆盖tostring方法
        return key +" ";
    }

    public int compareTo(KeyType another){
        int thisVal = this.key;
        int anotherVal = another.key;
        return(thisVal<anotherVal?-1:(thisVal==anotherVal?0:1));
    }

}

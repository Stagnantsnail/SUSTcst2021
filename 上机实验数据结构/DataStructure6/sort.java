import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
public class sort {
public static void main(String[] args) {
    List<Comp> list = new ArrayList<Comp>();
    list.add(new Comp("A1", 354));
    list.add(new Comp("A2", 567));
    list.add(new Comp("A3", 123));
    list.add(new Comp("A4", 234)); 
    list.add(new Comp("A5", 109)); 
    list.add(new Comp("B1", 56)); 
    list.add(new Comp("B2", 589)); 
    Collections.sort(list); // 销量
    System.out.println(list.toString());
    }}
    class Comp implements Comparable<Comp>{
    private String type;//种类
    private int num;//销售数量
    public Comp(String type, int num) {
        this.type = type;
        this.num = num;
    }
    public String gettype() {
        return type;
    }
    public void settype(String type) {
        this.type = type;
    }
    public int getnum() {
        return num;
    }
    public void setnum(int num) {
        this.num = num;
    }
    @Override
    public String toString() {
        return "电脑[种类" + type + ", 数量为" + num + "]";
    }

    @Override
    public int compareTo(Comp Comp) {           //重写Comparable接口的compareTo方法，
        return this.num - Comp.getnum();// 根据销量升序排列
    }
}
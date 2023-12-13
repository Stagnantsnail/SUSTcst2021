package java0429;

import java.util.Objects;
/**
 * @author sunhang
 */
public class compare {
    public static void main(String[] args) {
        String a = "sun";
        String b = "Sun";
        if (a.equals((b))) {
            System.out.println("a equals b");
        } else {
            System.out.println("a doesn't equals b");
        }

        String c = "(";
        String d ="(";
        if (Objects.equals(c, d)){
            System.out.println("c equals d");
        }else {
            System.out.println("a doesn't equals b");
        }
    }
}

package java0331;

/**
 * @author sunhang
 * @data 2022/3/31 - 10:21
 */
public class JavaExample4_1 {
    private int bank_account;
    private int password;
    private double balance;

    public void setBank_account(int bank_account) {
        this.bank_account = bank_account;
    }

    public int getBank_account() {
        return bank_account;
    }

    public void setPassword(int password) {
        this.password = password;
    }

    public int getPassword() {
        return password;
    }

    public void setBalance(double balance) {
        this.balance = balance;
    }

    public double getBalance() {
        return balance;
    }

    public String toString() {
        return "Account:" + bank_account + ",password:" + password + ", balance:" + balance;
    }

    public static void main(String args[]) {
        JavaExample4_1 sun = new JavaExample4_1();
        sun.setBank_account(138);
        sun.setPassword(123456);
        sun.setBalance(0.00);
        System.out.println(sun);
    }
}
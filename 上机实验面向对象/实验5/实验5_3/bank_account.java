package java0402.java5_3;
import java.util.Scanner;
/**
 * @author sunhang
 */
public class bank_account {
    String bankAccount;
    int password;
    String name;
    double balance;

    public bank_account(String bankAccount, int password, String name, double balance) {
        this.bankAccount = bankAccount;
        this.password = password;
        this.name = name;
        this.balance = balance;
    }

    public void Display() {
        System.out.println("Account:" + bankAccount);
        System.out.println("Name:" + name);
        System.out.println("Balance:" + balance);
    }

    public void Withdrawal() {
        while (true) {
            Scanner sc = new Scanner(System.in);
            System.out.println("Please enter a password:");
            int pass = sc.nextInt();
            if (pass == password) {
                System.out.println("Please enter the amount you need to withdraw:");
                int Withdrawal_amount = sc.nextInt();
                if (Withdrawal_amount <= balance) {
                    balance = balance - Withdrawal_amount;
                    System.out.println("balance：" + balance);
                } else {
                    System.out.println("The current balance is insufficient");
                }
                break;
            } else {
                System.out.println("The password you entered is wrong, please re-enter it!");
            }
        }
    }

    public void saveMoney() {
        this.balance += balance;
        System.out.println("Deposit amount:" + balance);
        System.out.println("balance：" + this.balance);
    }

    public void Transfer(String bank_account2) {
        this.bankAccount = bank_account2;
        System.out.println("Please enter the transfer amount:");
        Scanner sc = new Scanner(System.in);
        int transfer_money = sc.nextInt();
        this.balance -= transfer_money;
        System.out.println("balance:"+this.balance);
        sc.close();
    }
    public static class ABCBankCard extends bank_account{
        public ABCBankCard(String bankAccount, int password, String name, double balance){
            super(bankAccount,password,name,balance);
        }
    }

    public static class ICBCBankCard extends bank_account{
        public ICBCBankCard(String bankAccount, int password, String name, double balance){
            super(bankAccount,password,name,balance);
        }
    }

    public static class BCMBankCard extends bank_account{
        public BCMBankCard(String bankAccount, int password, String name, double balance){
            super(bankAccount,password,name,balance);
        }
    }

}
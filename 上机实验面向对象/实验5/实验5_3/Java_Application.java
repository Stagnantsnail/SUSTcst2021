package java0402.java5_3;
import java.util.Scanner;
/**
 * @author sunhang
 */
public class Java_Application extends bank_account {
    public Java_Application(String bankAccount, int password, String name, double balance) {
        super(bankAccount, password, name, balance);
    }

    public static void main(String[] args) {
            ABCBankCard abc = new ABCBankCard("123456", 654321, "sunhang", 100.00);
            ICBCBankCard icbc = new ICBCBankCard("123456", 654321, "sunhang", 100.00);
            BCMBankCard bcmb = new BCMBankCard("123456", 654321, "sunhang", 100.00);
            Scanner sc = new Scanner(System.in);
            System.out.println("A:ABCBankCard" + "\n"
                    + "ICBCBankCard" + "\n"
                    + "BCMBankCard");
            String sun = sc.next();
            switch (sun) {
                case "A":
                    System.out.println("Please enter the action you need to perform:");
                    System.out.println("1:Withdrawal operations");
                    System.out.println("2:Deposit operations");
                    System.out.println("3:Transfer operations");
                    System.out.println("4:Break the system");
                    System.out.println("5:Check the balance");

                    int a = sc.nextInt();
                    switch (a) {
                        case 1:
                            abc.Withdrawal();
                            break;
                        case 2:
                            abc.saveMoney();
                            break;
                        case 3:
                            String bank_account3=sc.next();abc.Transfer(bank_account3);
                            break;
                        case 4:
                            break;
                        case 5:
                            abc.Display();
                            break;
                    }
                    break;

                case "B":
                    System.out.println("Please enter the action you need to perform:");
                    System.out.println("1:Withdrawal operations");
                    System.out.println("2:Deposit operations");
                    System.out.println("3:Transfer operations");
                    System.out.println("4:Break the system");
                    System.out.println("5:Check the balance");

                    int ICB = sc.nextInt();
                    switch (ICB) {
                        case 1:
                            icbc.Withdrawal();
                            break;
                        case 2:
                            icbc.saveMoney();
                            break;
                        case 3:
                            String bank_account3=sc.next();icbc.Transfer(bank_account3);
                            break;
                        case 4:
                            break;
                        case 5:
                            icbc.Display();
                            break;
                    }
                    break;

                case "C":
                    System.out.println("Please enter the action you need to perform:");
                    System.out.println("1:Withdrawal operations");
                    System.out.println("2:Deposit operations");
                    System.out.println("3:Transfer operations");
                    System.out.println("4:Break the system");
                    System.out.println("5:Check the balance");

                    int bcm = sc.nextInt();
                    switch (bcm)
                    {
                        case 1:
                            bcmb.Withdrawal();
                            break;
                        case 2:
                            bcmb.saveMoney();
                            break;
                        case 3:
                            String bank_account3=sc.next();bcmb.Transfer(bank_account3);
                            break;
                        case 4:
                            break;
                        case 5:
                            bcmb.Display();
                            break;
                    }
                    break;
            }
        }
    }




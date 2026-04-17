package Encapsulation.L2;
import java.util.Scanner;

public class BankAccount {
    private int balance;

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        BankAccount ba = new BankAccount();
        int amount;
        while (true) {
            System.out.print("1. Deposit\n2. WithDrawal\n3. GetBalance\n4. EXIT\n Choose one Option:");
            int i = sc.nextInt();
            switch (i) {
                case 1:
                    System.out.print("Amount to be deposit: ");
                    amount = sc.nextInt();
                    ba.deposit(amount);
                    break;

                case 2:
                    System.out.print("Amount to be withdraw: ");
                    amount = sc.nextInt();
                    ba.withdraw(amount);
                    break;
                case 3:
                    System.out.println("Balance :" + ba.getbalance());
                    break;
                case 4:
                    System.out.println("Exiting...");
                    return;
                default:
                    System.out.println("choose crt option !");
                    break;
            }
        }
    }
    public int getbalance() {
        return balance;
    }

    private void withdraw(int amount) {
        if(amount>0 && amount<=balance)
        {
            this.balance -= amount;
            System.out.println("successfully withdrawn !");

        }
        else if(amount <= 0) {
            System.out.println("Amount must be greater than 0");
        }
        else{
            System.out.println("Insufficient balance");
        }
    }

    private void deposit(int amount) {
        if(amount >0)
        {
            this.balance += amount;
            System.out.println("successfully deposited !");

        }
        else{
            System.out.println("Entered deposit amount is incorrect should be more than 0");
        }
    }

}

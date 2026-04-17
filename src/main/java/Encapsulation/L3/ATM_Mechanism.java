package Encapsulation.L3;

import java.util.Scanner;

public class ATM_Mechanism {
    private int pin;
    private double balance;
//    setPin(int pin)
//    validatePin(int input)
//    deposit(int amount)
//    withdraw(int amount) → only if pin is correct
//    checkBalance(int pin)
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        ATM_Mechanism AM = new ATM_Mechanism();
        while (true) {
            System.out.print("1. SET PIN\n2. VALIDATE PIN\n3. DEPOSIT\n4. WITHDRAW\n5. CHECK BALANCE\n6. EXIT\n Choose one option: ");
            int option = sc.nextInt();
            switch (option) {
                case 1:
                    System.out.println("Enter PIN: ");
                    int PIN = sc.nextInt();
                    AM.setPin(PIN);
                    break;
                case 2:
                    System.out.println("Enter input to validate pin: ");
                    int input = sc.nextInt();
                    if(AM.validatePin(input)){
                        System.out.println("Pin is crt");
                    }
                    else{
                        System.err.println("Incorrect pin");
                    }
                    break;
                case 3:
                    System.out.println("Enter input to validate pin: ");
                    int input1 = sc.nextInt();
                    if(AM.validatePin(input1)){

                        System.out.println("Enter Amount to deposit: ");
                        int Amount = sc.nextInt();
                        AM.Deposit(Amount);
                        }
                    else{
                        System.err.println("Enter Valid pin");
                    }
                    break;
                case 4:
                    System.out.println("Enter input to validate pin: ");
                    int input3 = sc.nextInt();
                    if(AM.validatePin(input3)){

                    System.out.println("Enter Amount to withdraw: ");
                    int cash = sc.nextInt();
                    AM.withdawn(cash);
                    }
                    else{
                        System.err.println("Enter Valid pin");
                    }
                    break;
                case 5:
                    System.out.println("Enter input to validate pin: ");
                    int input2 = sc.nextInt();
                    if(AM.validatePin(input2)){
                        System.out.println("Balance: "+AM.checkBalance());
                        }
                    else{
                        System.err.println("Enter Valid pin");
                    }
                    break;
                case 6:
                    System.out.println("EXITING...");
                    return;
                default:
                    System.out.println("Choose valid options");
            }
        }
    }

    public double checkBalance() {
        return this.balance;
    }

    private void withdawn(int cash) {
        if (cash > 0 && cash <= this.balance) {
            this.balance -= cash;
            System.out.println("withdraw successfull");
        } else {
            System.err.println("No amount withdrawn");
        }
    }

    public void Deposit(int amount) {
        if(amount > 0){
        this.balance += amount;
            System.out.println("Amount deposited");
        }
        else{
            System.err.println("No amount deposited");
        }
    }

    public boolean validatePin(int input) {
        if(input>=1000 && input <=9999 && input == this.pin ){
            return true;
        }
        else{
            return false;
        }
    }

    public void setPin(int input) {
        this.pin = input;
        System.out.println("PIN SET SUCESSFULLY!");
    }


}

package Encapsulation.L2;

import java.util.Scanner;

public class LoginSystem {
    private String password;
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        LoginSystem ls= new LoginSystem();
        String input;
        while (true) {
            System.out.print("1. set password\n2. login\n3. EXIT\n Choose one Option:");
            int i = sc.nextInt();
            sc.nextLine();
            switch (i) {
                case 1:
                    System.out.print("Enter input: ");
                    input = sc.nextLine();
                    ls.SetPassword(input);
                    break;

                case 2:
                    System.out.print("Enter password to login: ");
                    String logininput = sc.nextLine();
                    if(ls.checkpassword(logininput))
                    {
                        System.out.println("login successfully");
                    }
                    else{
                        System.out.println("invalid password");
                    }
                    break;
                case 3:
                    System.out.println("Exiting...");
                    return;
                default:
                    System.out.println("choose crt option !");
                    break;
            }
        }
    }

    private boolean checkpassword(String logininput) {
        if(logininput.equals(this.password) && logininput!= null)
        {
            return true;
        }
        else{
            return false;
        }
    }
    public void SetPassword(String input) {
        if(validPassword(input)) {
            this.password = input;
            System.out.println("successfully set password!");
        }
        else{
            System.out.println("Invalid password! Must be at least 6 characters");
        }
    }

    private boolean validPassword(String input) {
        return input.length()>=6;
    }
}

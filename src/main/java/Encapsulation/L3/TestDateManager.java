package Encapsulation.L3;

import java.util.Scanner;

public class TestDateManager {
    private String username;
    private String password;

    public TestDateManager (String input1,String input2){
        if (input1 != null && !input1.isEmpty()) {
            this.username = input1;
        }

        if (input2 != null && input2.length() >= 6) {
            this.password = input2;
        } else {
            System.out.println("Invalid password! Must be at least 6 characters");
        }
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter input1: ");
        String input1 = sc.nextLine();
        System.out.print("Enter input2: ");
        String input2 = sc.nextLine();
        TestDateManager tdm = new TestDateManager(input1,input2);
        System.out.println("The username: "+ tdm.getUsername());
        System.out.print("Enter password to verify: ");
        String check = sc.nextLine();

        if (tdm.checkPassword(check)) {
            System.out.println("Password matched!");
        } else {
            System.out.println("Wrong password!");
        }
    }

    public String getUsername() {
        return this.username;
    }

    public boolean checkPassword(String input) {
        return password != null && password.equals(input);
    }
}

package Encapsulation.L3;

import java.util.Scanner;

public class BrowserSettings {
    private String browserName;

    public static void main(String[] args) {
        System.out.print("Enter input: ");
        Scanner sc = new Scanner(System.in);
        BrowserSettings bs = new BrowserSettings();
        String input = sc.nextLine();
        bs.setBrowser(input);
        if (bs.getBrowser() != null) {
            System.out.println("Browser name: " + bs.getBrowser());
        }
    }

    public String getBrowser() {
        return browserName;
    }

    public void setBrowser(String input) {
        if(input!= null && input.equalsIgnoreCase("chrome" )||input!= null && input.equalsIgnoreCase("firefox" ))
        {
            this.browserName = input;
        }
        else{
            System.err.println("Only chrome and firefox are supported");
        }
    }
}

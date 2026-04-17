package String.Basics;

import java.util.Scanner;

public class Palindrome {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the string input: ");
        String input = sc.nextLine();
        if(palindrome(input.toLowerCase())){
            System.out.println("It is a palindrome");
        }
        else{
            System.out.println("Not a palindrome!");
        }
    }

    public static boolean palindrome(String input) {

        input = input.replace(" ","");
        input = input.replaceAll("[^a-z0-9]","");
        int i =0;
        int j = input.length()-1;
        while(i < j)
        {
            if(input.charAt(i) != input.charAt(j)){
                return false;
            }
            i++;
            j--;
        }
        return true;
    }

}

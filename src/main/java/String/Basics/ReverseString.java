package String.Basics;

import java.util.Scanner;

public class ReverseString {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the string input: ");
        String input = sc.nextLine();
        StringReverseWithoutMethod(input);
        StringReverseWithMethod(input);


    }

    private static void StringReverseWithMethod(String input) {
        StringBuilder sb = new StringBuilder(input);
        System.out.println("Reverse string with build in method : "+sb.reverse());
    }

    private static void StringReverseWithoutMethod(String input) {
        StringBuilder sb = new StringBuilder(input);
        char temp;
        int i =0;
        int j=input.length()-1;
        while(i<j){
            temp = sb.charAt(i);
            sb.setCharAt(i, sb.charAt(j));
            sb.setCharAt(j,temp);
            i++;
            j--;
        }
        System.out.println("Reverse string without build in method : "+sb);
    }
}
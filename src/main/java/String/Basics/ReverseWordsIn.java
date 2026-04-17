package String.Basics;

import java.util.Scanner;

public class ReverseWordsIn {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the string input: ");
        String input = sc.nextLine();
        ReverseWords(input);
    }

    private static void ReverseWords(String input) {
        StringBuilder sb = new StringBuilder(input);
        StringBuilder result = new StringBuilder();
        int i = sb.length()-1;
        int j;
        while(i>=0)
        {
            while(i>=0 && sb.charAt(i) == ' ') // skipping the spaces at the end
            {
                i--;
            }
            j=i;
            while(i>=0 && sb.charAt(i) != ' ') // navigating till the space
            {
                i--;
            }
            if(j>=0){
                System.out.print(sb.substring(i+1,j+1).concat(" "));
            }
        }
        System.out.println(result.toString().trim());
    }
}

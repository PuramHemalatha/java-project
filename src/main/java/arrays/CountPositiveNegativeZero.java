package arrays;

import java.util.Arrays;
import java.util.Scanner;

public class CountPositiveNegativeZero {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("the size of an array is: ");
        int size = sc.nextInt();
        int array[] = new int[size];
        for (int i = 0; i < size; i++) {
            System.out.print("Enter array[" + i + "]: ");
            array[i] = sc.nextInt();
        }
        System.out.println(Arrays.toString(array)); //It will print an array
        System.out.println(CountPositiveNegativeZeroelements(array));
    }

    public static String CountPositiveNegativeZeroelements(int[] array) {
        int positive =0;
        int negative = 0;
        int zero = 0;
        for(int i=0;i<array.length;i++)
        {
            if(array[i] > 0)
            {
                positive ++;
            }
            else if(array[i]<0)
            {
                 negative ++;
            }
            else{
                zero++;
            }
        }
        return "positive: "+positive+"\nNegative: " + negative+"\nZero: "+zero;
    }
}

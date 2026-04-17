package arrays;

import java.util.Arrays;
import java.util.Scanner;

public class ReplaceWithNewNumber {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("the size of an array is: ");
        int size = sc.nextInt();
        int array[] = new int[size];
        for (int i = 0; i < size; i++) {
            System.out.print("Enter array[" + i + "]: ");
            array[i] = sc.nextInt();
        }
        System.out.println(Arrays.toString(NegativeNumbersWithZero(array)));
        System.out.println(Arrays.toString(EvenNumbersWith1(array)));
    }

    public static int[] NegativeNumbersWithZero(int[] array) {
        for(int i=0;i<array.length;i++)
        {
            if(array[i]<0)
            {
                array[i] = 0;
            }
        }
        return array;
    }
    public static int[] EvenNumbersWith1(int[] array) {
        for(int i=0;i<array.length;i++)
        {
            if(array[i]%2==0)
            {
                array[i] = -1;
            }
        }
        return array;
    }
}

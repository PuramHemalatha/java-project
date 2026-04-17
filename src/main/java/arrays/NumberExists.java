package arrays;

import java.util.Arrays;
import java.util.Scanner;

public class NumberExists {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int number = 2;
        System.out.print("the size of an array is: ");
        int size = sc.nextInt();
        int array[] = new int[size];
        for (int i = 0; i < size; i++) {
            System.out.print("Enter array[" + i + "]: ");
            array[i] = sc.nextInt();
        }
        System.out.println(numberexist(array,number)?"found an element":"element not found");
        System.out.println("Count of element present in an array: "+numbercount(array,number));
        GreaterThanK(array,number);

    }

    private static void GreaterThanK(int[] array, int number) {
        System.out.print("[");
        for(int i=0;i<array.length;i++)
        {
            if(array[i]>number){
                System.out.print(array[i]+", ");
            }
        }
        System.out.println("]");
    }

    private static int numbercount(int[] array, int number) {
        int count = 0;
        for(int i=0;i<array.length;i++) {
            if (array[i] == number) {
                count++;
            }
        }
        return count;
    }

    private static boolean numberexist(int[] array, int number) {
        for(int i=0;i<array.length;i++)
        {
            if(array[i] ==  number)
            {
                return true;
            }
        }
        return false;
    }


}

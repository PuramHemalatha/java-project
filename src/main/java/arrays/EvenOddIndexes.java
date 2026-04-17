package arrays;

import java.util.Arrays;
import java.util.Scanner;

public class EvenOddIndexes {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Size of an array: ");
        int size = sc.nextInt();
        int array[] = new int[size];
        for (int i = 0; i < size; i++) {
            System.out.print("Enter array[" + i + "]: ");
            array[i] = sc.nextInt();
        }
        EvenIndexes(array);
        OddIndexes(array);
    }

    public static void EvenIndexes(int[] array) {
        System.out.print("elements at even indexes: [");
        for(int i =0;i<array.length;i+=2)
        {
                System.out.print(array[i]+" ,");
        }
        System.out.println("]");
    }
    public static void OddIndexes(int[] array) {
        System.out.print("elements at Odd indexes: [");
        for(int i =1;i<array.length;i+=2)
        {
                System.out.print(array[i]+" ,");
        }
        System.out.println("]");
    }
}

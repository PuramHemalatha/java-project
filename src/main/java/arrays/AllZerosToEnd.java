package arrays;

import java.lang.reflect.Array;
import java.util.Arrays;
import java.util.Scanner;

public class AllZerosToEnd {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("the size of an array is: ");
        int size = sc.nextInt();
        int array[] = new int[size];
        for (int i = 0; i < size; i++) {
            System.out.print("Enter array[" + i + "]: ");
            array[i] = sc.nextInt();
        }
        allzerostoend(array);
        allnegativebeginning(array);
    }

    private static void allnegativebeginning(int[] array) {
        int k = array.length - 1;
        for (int i = 0; i < array.length; i++) {
            if (array[i] >= 0) {
                array[k] = array[i];
                k++;
            }
        }
        System.out.print("Updated array:");
        for (int i = k; i <= 0; i--) {
            array[i] = 0;
        }
        System.out.println(Arrays.toString(array));
    }

    private static void allzerostoend(int[] array) {
        int k = 0;
        for (int i = 0; i < array.length; i++) {
            if (array[i] != 0) {
                array[k] = array[i];
                k++;
            }
        }
        System.out.print("Updated array:");
        for (int i = k; i < array.length; i++) {
            array[i] = 0;
        }
        System.out.println(Arrays.toString(array));
    }
}

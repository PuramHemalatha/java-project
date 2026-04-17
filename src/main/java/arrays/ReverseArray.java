package arrays;

import java.util.Arrays;
import java.util.Scanner;

public class ReverseArray {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("the size of an array is: ");
        int size = sc.nextInt();
        int array[] = new int[size];
        for (int i = 0; i < size; i++) {
            System.out.print("Enter array[" + i + "]: ");
            array[i] = sc.nextInt();
        }
        System.out.println(Arrays.toString(reversearray(array)));
    }

    public static int[] reversearray(int[] array) {
        int i =0;
        int temp = 0;
        for(int j=array.length-1;j>= array.length/2;j--)
        {
            temp = array[i];
            array[i] = array[j];
            array[j] = temp;
            i++;
        }
        return array;
    }
}

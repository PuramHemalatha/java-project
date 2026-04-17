package arrays;

import java.util.Arrays;
import java.util.Scanner;

public class SumOfArrayElements {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("the size of an array is: ");
        int size = sc.nextInt();
        int array[] =  new int[size];
        for(int i=0;i<size;i++)
        {
            System.out.print("Enter array["+i+"]: ");
            array[i] = sc.nextInt();
        }
        System.out.println(Arrays.toString(array)); //It will print an array
        System.out.println("sum of array elements: "+sumelements(array));
        System.out.println("Average of array elements: "+(sumelements(array)/array.length));

    }
    private static int sumelements(int[] array) {
        int sum =0;
        for(int i=0;i<array.length;i++)
        {
            sum+= array[i];
        }
        return sum;
    }
}

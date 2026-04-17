package arrays;

import java.util.Arrays;
import java.util.Scanner;

public class LargestSmallestElementsOfArray {
    public static int largestelement(int[] array)
    {
        int max = array[0];
        for(int i=1;i<array.length;i++)
        {
            if(array[i]>max)
            {
                max = array[i];
            }
        }
        return max;
    }
    public static int smallestelement(int[] array)
    {
        int min = array[0];
        for(int i=1;i<array.length;i++)
        {
            if(array[i]<min)
            {
                min = array[i];
            }
        }
        return min;
    }
    public static int secondelement(int max,int[] array)
    {
        int secondmax = Integer.MIN_VALUE;
        for(int i=0;i<array.length;i++)
        {
            if(array[i]<max && array[i]>secondmax)
            {
                secondmax = array[i];
            }
        }
        return secondmax;
    }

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
        //Arrays.sort(array);
        System.out.println("Largest element of an arrays: "+largestelement(array));
        System.out.println("Smallest element of an arrays: "+smallestelement(array));
        System.out.println("Second largest element if an array: "+secondelement(largestelement(array),array));

    }
}

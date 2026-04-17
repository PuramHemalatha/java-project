package arrays;

import java.util.Arrays;
import java.util.Scanner;

public class RemoveOccurrencesGivenValue {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("the size of an array is: ");
        int size = sc.nextInt();
        System.out.print("value: ");
        int val = sc.nextInt();
        int array[] = new int[size];
        for (int i = 0; i < size; i++) {
            System.out.print("Enter array[" + i + "]: ");
            array[i] = sc.nextInt();
        }
        removeoccurrencesgivenvalue(array,val);
    }

    public static void removeoccurrencesgivenvalue(int[] array, int val) {
        int k =0;
        for(int i=0;i<array.length;i++)
        {
            if(val != array[i])
            {
               array[k]= array[i] ;
               k++;
            }
        }
        System.out.println("Number of elements after removal: "+k);
        System.out.print("Updated array: [");
        for(int i=0;i<k;i++)
        {
            if(i!=k-1)
            System.out.print(array[i]+", ");
            else{
                System.out.print(array[i]);
            }
        }
        System.out.print("]");
    }
}

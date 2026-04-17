package arrays;

import java.util.Scanner;

public class CheckArrayIsSorted {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("the size of an array is: ");
        int size = sc.nextInt();
        int array[] = new int[size];
        for (int i = 0; i < size; i++) {
            System.out.print("Enter array[" + i + "]: ");
            array[i] = sc.nextInt();
        }
        if(checkarrayissorted(array)){
                System.out.println("Array is sorted");
        }
        else{
            System.out.println("Array is not sorted");
        }
    }

    public static boolean checkarrayissorted(int[] array) {
        for(int i=0;i<array.length-1;i++)
        {
            if(array[i] > array[i+1]) {
                return false;
            }
        }
        return true;
    }
}

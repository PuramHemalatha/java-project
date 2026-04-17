package arrays;

import java.util.Scanner;

public class DuplicateElementsArrays {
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
        duplicateelementsarrays(array);
    }

    private static void duplicateelementsarrays(int[] array) {
        for(int i=0;i<array.length;i++)
        {
            int count = 1;
            for(int j=i+1;j<array.length;j++)
            {
                if(array[i] == array[j]){
                    count +=1;
                }
            }
            if(!alreadycounted(array,i))
            {
                System.out.println("Count of " + array[i] + " is: " + count);
            }
        }
    }
    public static boolean alreadycounted(int[] array,int k)
    {
        for(int i=0;i<k;i++)
        {
            if(array[i] == array[k])
            {
                return true;
            }
        }
        return false;
    }
}

package arrays;

import java.util.Scanner;

public class DivisibleBy {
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
        System.out.println("DivisibleBy 3 or 5 count: "+DivisibleBy3or5(array));
    }

    private static int DivisibleBy3or5(int array[]) {
        int count=0;
        for(int i=0;i<array.length;i++)
        {
            if(array[i]%3==0 || array[i]%5==0)
            {
                count++;
            }
        }
        return count;
    }
}

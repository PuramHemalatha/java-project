package arrays;

import java.util.Arrays;
import java.util.Scanner;

public class EvenOddElements {
        public static void main(String[] args) {
            Scanner sc = new Scanner(System.in);
            System.out.print("the size of an array is: ");
            int size = sc.nextInt();
            int array[] = new int[size];
            for (int i = 0; i < size; i++) {
                System.out.print("Enter array[" + i + "]: ");
                array[i] = sc.nextInt();
            }
            System.out.println(Arrays.toString(array)); //It will print an array
            System.out.println("even elements: " + evenelements(array));
            System.out.println("odd elements: " + oddelements(array));
        }

        public static int evenelements(int[] array) {
            int even = 0;
            for(int i=0;i<array.length;i++) {
                if (array[i] % 2 == 0) {
                    even++;
                    System.out.print(array[i]+", ");
                }
            }
            System.out.println();
            return even;
        }
    public static int oddelements(int[] array) {
        int odd =0;
        for(int i=0;i<array.length;i++) {
            if (array[i] % 2 != 0) {
                odd++;
                System.out.print(array[i]+", ");
            }
        }
        System.out.println();
        return odd;
    }
    }
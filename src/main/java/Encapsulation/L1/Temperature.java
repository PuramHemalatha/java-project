package Encapsulation.L1;
import java.util.Scanner;

public class Temperature {
    private float celsius ;

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Temperature tp = new Temperature();
        System.out.print("Enter an temperature: ");
        float input = sc.nextFloat();
        tp.set_temp(input);
        System.out.println("Temperature: "+tp.get_temp());
    }

    public float get_temp() {
        return celsius;
    }

    public void set_temp(float input) {
        if(input >= -273.15) {
            this.celsius = input;
        }
        else{
            System.out.println("Temperature cannot be below absolute zero (-273.15°C)");
        }
    }
}

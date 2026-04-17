package Encapsulation.L3;

import java.util.Scanner;

public class EmployeeSalary {
    private double salary;

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        EmployeeSalary es = new EmployeeSalary();
        System.out.print("Enter input: ");
        double input = sc.nextDouble();
        es.setSalary(input);
        System.out.println("Salary: " + es.getSalary());
        System.out.print("Enter increment percentage: ");
        int percent = sc.nextInt();
        es.increaseSalary(percent);
        System.out.println("Updated Salary: " + es.getSalary());

    }

    private void increaseSalary(int percent) {
        if (percent > 0 && percent <= 100)
        {
            this.salary += this.salary/100*percent;
            System.out.println("Salary increased successfully!");
        }
        else {
            System.out.println("Invalid percentage!");
        }
    }

    public double getSalary() {
        return salary;
    }

    public void setSalary(double input) {
        if (input > 0) {
            this.salary = input;
        } else {
            System.out.println("Salary must be greater than 0");
        }
    }
}

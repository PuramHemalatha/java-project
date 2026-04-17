package Encapsulation.L1;

import java.util.Scanner;

public class Student {
    private Byte marks;
    public static void main(String[] args)
    {
        Scanner sc = new Scanner(System.in);
        Student s = new Student();
        System.out.print("Enter student marks: ");
        byte input = sc.nextByte();
        s.set_marks(input);
        System.out.println("Student marks: "+s.get_marks());
    }
    public byte get_marks() {
       return marks;
    }

    public void set_marks(Byte marks) {
        if(marks>0 && marks<=100)
        {
            this.marks = marks;
        }
        else {
            System.out.println("Not a valid marks");
        }
    }
}

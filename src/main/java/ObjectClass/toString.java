package ObjectClass;

public class toString {
    public static void main(String[] args)
    {
        Student s = new Student();
        System.out.println(s);
    }
}
class Student
{
    int id=101;
    String name = "Lilly";
    public void attendance()
    {
        System.out.println("Present");
    }
    public String toString(){
        attendance();
        return "Name if the student with "+id+" is "+name;
    }
}

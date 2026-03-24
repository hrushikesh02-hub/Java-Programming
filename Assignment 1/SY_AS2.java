import java.util.*;

class student {
    String name;
    String prn;
    String lname;
    int rollno;
    float cgpa;
    String div;
    String Class;
}

public class SY_AS2 {
    public static void main(String[] args) {
        student s = new student();
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter Class : ");
        s.Class = sc.next();
        System.out.print("Enter Division : ");
        s.div = sc.next();
        System.out.print("Enter First Name : ");
        s.name = sc.next();
        System.out.print("Enter Last Name : ");
        s.lname = sc.next();
        System.out.print("Enter PRN : ");
        s.prn = sc.next();
        System.out.print("Enter Roll No. : ");
        s.rollno = sc.nextInt();
        System.out.print("Enter CGPA : ");
        s.cgpa = sc.nextFloat();
        System.out.println("\nClass : " + s.Class);
        System.out.println("Divsion : " + s.div);
        System.out.println("Name : " + s.name + " " + s.lname);
        System.out.println("PRN : " + s.prn);
        System.out.println("Roll No. : " + s.rollno);
        System.out.println("Marks : " + s.cgpa);
    }
}
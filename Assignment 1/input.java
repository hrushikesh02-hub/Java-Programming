import java.util.*;

public class input {
    public static void main(String[] args) {
        Scanner console = new Scanner(System.in);
        System.out.println("Enter your age : ");
        int age = console.nextInt();
        System.out.println("Your Age : " + age);
        System.out.print("Enter your birth month : ");
        String month = console.next();
        System.out.println("Your birth month : " + month);
    }
}
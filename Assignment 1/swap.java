import java.util.Scanner;

public class swap {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter value of a: ");
        int a = sc.nextInt();

        System.out.print("Enter value of b: ");
        int b = sc.nextInt();

        int x = a;
        int y = b;

        // Using third variable
        System.out.println("\nUsing third variable:");
        System.out.println("Before swapping: " + x + " " + y);

        int temp = x;
        x = y;
        y = temp;

        System.out.println("After swapping: " + x + " " + y);

        // Using addition and subtraction
        x = a;
        y = b;
        System.out.println("\nUsing addition and subtraction:");
        System.out.println("Before swapping: " + x + " " + y);

        x = x + y;
        y = x - y;
        x = x - y;

        System.out.println("After swapping: " + x + " " + y);

        // Using multiplication and division
        x = a;
        y = b;
        System.out.println("\nUsing multiplication and division:");
        System.out.println("Before swapping: " + x + " " + y);

        x = x * y;
        y = x / y;
        x = x / y;

        System.out.println("After swapping: " + x + " " + y);

        // Using bitwise XOR
        x = a;
        y = b;
        System.out.println("\nUsing bitwise XOR:");
        System.out.println("Before swapping: " + x + " " + y);

        x = x ^ y;
        y = x ^ y;
        x = x ^ y;

        System.out.println("After swapping: " + x + " " + y);

        sc.close();
    }
}
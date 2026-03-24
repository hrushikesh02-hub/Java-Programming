public class ThrowExample {
    static void checkNumber(int num) {
        if (num < 0) {
            throw new ArithmeticException("Negative number not allowed");
        } else {
            System.out.println("Number is positive");
        }
    }

    public static void main(String[] args) {
        try {
            checkNumber(-5);
        } catch (ArithmeticException e) {
            System.out.println("Exception: " + e.getMessage());
        }
    }
}
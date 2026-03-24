public class FinallyExample {
    public static void main(String[] args) {
        try {
            int num = 25 / 5;
            System.out.println("Result: " + num);
        } catch (Exception e) {
            System.out.println("Exception occurred");
        } finally {
            System.out.println("Finally block executed");
        }
    }
}
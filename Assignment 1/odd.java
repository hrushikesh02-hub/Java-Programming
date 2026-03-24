public class odd {
    public static void main(String[] args) {
        int oddsum = 0;
        int oddcount = 0;
        for (int i = 1; i <= 100; i++) {
            if (i % 2 != 0) {
                System.out.println(i);
                oddsum += i;
                oddcount += 1;
            }
        }
        System.out.println("Odd Sum : " + oddsum);
        System.out.println("Odd count : " + oddcount);
    }
}
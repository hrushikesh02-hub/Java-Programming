public class palindromeno {
    static boolean isPalindrome(int x) {
        int temp = x;
        int rem;
        int rev = 0;
        while (temp != 0) {
            rem = temp % 10;
            rev = rev * 10 + rem;
            temp /= 10;
        }
        if (rev == x) {
            return true;
        } else {
            return false;
        }
    }

    public static void main(String[] args) {
        for (int i = 1; i <= 100; i++) {
            if (isPalindrome(i)) {
                System.out.println(i);
            }
        }
    }
}
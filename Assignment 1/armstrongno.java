public class armstrongno {
    static boolean isArmstrong(int x) {
        int rem;
        int temp = x;
        int digits = 0;
        int sum = 0;
        while (temp != 0) {
            digits++;
            temp /= 10;
        }
        temp = x;
        while (temp != 0) {
            rem = temp % 10;
            int m = 1;
            for (int i = 1; i <= digits; i++) {
                m *= rem;
            }
            sum += m;
            temp /= 10;
        }
        if (sum == x)
            return true;
        else
            return false;
    }

    public static void main(String[] args) {
        for (int i = 1; i <= 1000; i++) {
            if (isArmstrong(i)) {
                System.out.println(i);
            }
        }
    }
}
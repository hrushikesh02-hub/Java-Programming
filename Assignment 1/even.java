public class even {
    public static void main(String[] args) {
        int evensum = 0;
        int evencount = 0;
        for (int i = 1; i <= 10; i++) {
            if (i % 2 == 0) {
                System.out.println(i);
                evensum += i;
                evencount += 1;
            }
        }
        System.out.println("Even Sum : " + evensum);
        System.out.println("Even count : " + evencount);
    }
}
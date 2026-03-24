abstract class Bank {
    abstract void interest();
}

class SBI extends Bank {
    void interest() {
        System.out.println("Interest is 6%");
    }
}

public class Abstract4 {
    public static void main(String[] args) {
        Bank b = new SBI();
        b.interest();
    }
}
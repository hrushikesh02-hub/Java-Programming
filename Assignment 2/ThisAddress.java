class Demo {
    void show() {
        System.out.println(this);
    }
}

public class ThisAddress {
    public static void main(String[] args) {
        Demo d1 = new Demo();
        Demo d2 = new Demo();
        System.out.println(d1);
        System.out.println(d2);
        d1.show();
        d2.show();
    }
}
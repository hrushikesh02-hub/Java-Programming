interface Test {
    default void display() {
        System.out.println("Default method");
    }
}

class Demo implements Test {
}

public class Interface4 {
    public static void main(String[] args) {
        Demo d = new Demo();
        d.display();
    }
}
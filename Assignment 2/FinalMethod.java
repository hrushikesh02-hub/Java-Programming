class Parent {
    final void show() {
        System.out.println("Final method in parent");
    }
}

class Child extends Parent {
    // cannot override show()
}

public class FinalMethod {
    public static void main(String[] args) {
        Child c = new Child();
        c.show();
    }
}
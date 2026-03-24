abstract class Shape {
    abstract void draw();

    void show() {
        System.out.println("Drawing shape");
    }
}

class Circle extends Shape {
    void draw() {
        System.out.println("Circle drawn");
    }
}

public class Abstract3 {
    public static void main(String[] args) {
        Circle c = new Circle();
        c.show();
        c.draw();
    }
}
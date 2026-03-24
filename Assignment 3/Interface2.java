interface Vehicle {
    void run();
}

class Car implements Vehicle {
    public void run() {
        System.out.println("Car is running");
    }
}

public class Interface2 {
    public static void main(String[] args) {
        Vehicle v = new Car();
        v.run();
    }
}
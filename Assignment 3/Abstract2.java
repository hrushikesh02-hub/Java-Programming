abstract class Vehicle {
    void start() {
        System.out.println("Vehicle starts");
    }
}

class Bike extends Vehicle {
}

public class Abstract2 {
    public static void main(String[] args) {
        Bike b = new Bike();
        b.start();
    }
}
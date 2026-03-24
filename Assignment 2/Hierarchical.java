class Vehicle {
    void start() {
        System.out.println("Vehicle starts");
    }
}

class Bike extends Vehicle {
    void ride() {
        System.out.println("Bike is riding");
    }
}

class Car extends Vehicle {
    void drive() {
        System.out.println("Car is driving");
    }
}

public class Hierarchical {
    public static void main(String[] args) {
        Bike b = new Bike();
        Car c = new Car();
        b.start();
        b.ride();
        c.start();
        c.drive();
    }
}
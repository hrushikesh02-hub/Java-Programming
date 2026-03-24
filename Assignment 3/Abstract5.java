abstract class Person {
    Person() {
        System.out.println("Person constructor");
    }
}

class Student extends Person {
}

public class Abstract5 {
    public static void main(String[] args) {
        Student s = new Student();
    }
}
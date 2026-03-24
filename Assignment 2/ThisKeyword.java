class Student {
    int id;
    String name;

    void setData(int id, String name) {
        this.id = id; // refers to current object
        this.name = name;
    }

    void display() {
        System.out.println("ID: " + id);
        System.out.println("Name: " + name);
    }
}

public class ThisKeyword {
    public static void main(String[] args) {
        Student s = new Student();
        s.setData(101, "Amit");
        s.display();
    }
}
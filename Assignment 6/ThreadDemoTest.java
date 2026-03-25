class ThreadDemo extends Thread {
    public void run() {
        System.out.println("Thread is running");
    }
}
class ThreadDemoTest {
    public static void main(String args[]) {
        ThreadDemo t1 = new ThreadDemo();
        ThreadDemo t2 = new ThreadDemo();
        t1.start();
        t2.start();
        System.out.println(t1.getName());
        System.out.println(t2.getName());

        t1.setName("AS2");
        t2.setName("AS1");

        System.out.println(t1.getName());
        System.out.println(t2.getName());

    }
}
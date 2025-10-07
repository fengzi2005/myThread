package waitAndWake;

public class Demo11 {
    public static void main(String[] args) {
        Thread t1 = new Cook();
        Thread t2 = new Foodie();

        t1.start();
        t2.start();
    }
}

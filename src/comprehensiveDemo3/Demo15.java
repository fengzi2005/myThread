package comprehensiveDemo3;

import comprehensiveDemo2.myThread14;

public class Demo15 {
    public static void main(String[] args) {
        Runnable r = new myThread15();

        Thread t1 = new Thread(r,"线程一");
        Thread t2 = new Thread(r,"线程二");

        t1.start();
        t2.start();
    }
}

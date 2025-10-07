package comprehensiveDemo4;

public class Demo17 {
    public static void main(String[] args) {
        Thread t1 = new myThread17("张三");
        Thread t2 = new myThread17("李四");
        Thread t3 = new myThread17("王五");
        Thread t4 = new myThread17("赵六");
        Thread t5 = new myThread17("钱七");

        t1.start();
        t2.start();
        t3.start();
        t4.start();
        t5.start();
    }
}

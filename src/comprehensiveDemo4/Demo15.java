package comprehensiveDemo4;

public class Demo15 {
    public static void main(String[] args) {


        Runnable r = new myThread15();

        Thread t1 = new Thread(r, "张三");
        Thread t2 = new Thread(r, "李四");
        Thread t3 = new Thread(r, "王五");
        Thread t4 = new Thread(r, "赵六");
        Thread t5 = new Thread(r, "钱七");

        t1.start();
        t2.start();
        t3.start();
        t4.start();
        t5.start();
    }


}

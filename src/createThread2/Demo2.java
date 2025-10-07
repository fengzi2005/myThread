package createThread2;

public class Demo2 {
    /*
    多线程第二种实现方式：继承Runnable类 实现run()方法
    将Runnable实现类传递给Thread构造方法
    好处：可以继承其他类
     */
    public static void main(String[] args) {
        //创建Runnable的实现类对象
        Runnable r = new myThread2();
        //创建线程对象
        Thread t1 = new Thread(r);
        Thread t2 = new Thread(r);
        //启动线程
        t1.start();
        t2.start();

    }
}

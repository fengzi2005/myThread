package createThread1;
/*
多线程
并发：一个cpu处理多个线程
并行：多个cpu处理多个线程
 */
/*
多线程的第一种实现方法：继承Thread类
 */

public class Demo1 {
    public static void main(String[] args) {
        //创建线程对象
        Thread t1 = new myThread1("线程1");
        Thread t2 = new myThread1("线程2");
        //启动线程
        t1.start();
        t2.start();
    }
}

package threadMature;

import createThread1.myThread1;

public class Demo4 {
    public static void main(String[] args) {
        /*
        多线程常用方法
         */
        //1.取名命名
        System.out.println("===========");
        //setName() getName()
        Thread t1 = new myThread4();
        Thread t2 = new myThread4();
        t1.setName("线程一");
        t2.setName("线程二");
        String name = t1.getName();
        System.out.println(name);
        System.out.println("==================");
        //2.静态方法Thread.currentThread()获取当前线程的对象
        System.out.println(Thread.currentThread().getName());
        System.out.println("==================");
        //3.静态方法sleep(long l) 让当前进程休眠...毫秒

        /*
        4.getPriority() 获取优先级 默认都是5
          setPriority(9) 设置优先级 优先级越高抢占cpu可能性越大 不代表一定抢得到
         */
        int priority1 = t1.getPriority();
        int priority2 = t2.getPriority();

        t1.setPriority(10);
        t2.setPriority(1);


        //启动线程
        t1.start();
        t2.start();
    }
}

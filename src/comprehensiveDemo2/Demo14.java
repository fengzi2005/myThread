package comprehensiveDemo2;

import comprehensiveDemo1.myThread13;

public class Demo14 {
    public static void main(String[] args) {
        //创建Runnable对象
        Runnable r = new myThread14();
        //创建线程对象
        Thread t1 = new Thread(r,"小红");
        Thread t2 = new Thread(r,"小明");
        //开启线程
        t1.start();
        t2.start();
    }
}

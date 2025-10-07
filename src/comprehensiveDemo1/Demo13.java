package comprehensiveDemo1;

public class Demo13 {
    public static void main(String[] args) {
        //创建Runnable实现类对象
        Runnable r = new myThread13();
        //创建线程
        Thread t1 = new Thread(r,"窗口一");
        Thread t2 = new Thread(r,"窗口二");
        //开启线程
        t1.start();
        t2.start();
    }
}

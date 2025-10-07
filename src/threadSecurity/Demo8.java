package threadSecurity;

public class Demo8 {
    public static void main(String[] args) {
       /*
    线程安全
     */
        //创建Runnable对象
        Runnable r = new myThread8();
        //创建线程
    /*
    构造方法第二个参数可传入线程名
     */
        Thread t1 = new Thread(r,"窗口一");
        Thread t2 = new Thread(r,"窗口二");
        Thread t3 = new Thread(r,"窗口三");

        //启动线程
        t1.start();
        t2.start();
        t3.start();
    }

}

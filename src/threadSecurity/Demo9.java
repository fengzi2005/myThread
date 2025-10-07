package threadSecurity;

public class Demo9 {
    public static void main(String[] args) {
        //创建线程
        Thread t1 = new myThread9("窗口一");
        Thread t2 = new myThread9("窗口二");
        Thread t3 = new myThread9("窗口三");
        //启动线程
        t1.start();
        t2.start();
        t3.start();
    }
}

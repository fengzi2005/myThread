package threadSecurity;

public class Demo10 {
    //手动上锁
    /*
    1.锁要唯一
    2.锁不嵌套 否则容易出现死锁
     */
    public static void main(String[] args) {
        Thread t1 = new myThread10("窗口一");
        Thread t2 = new myThread10("窗口二");
        Thread t3 = new myThread10("窗口三");

        t1.start();
        t2.start();
        t3.start();
    }


}

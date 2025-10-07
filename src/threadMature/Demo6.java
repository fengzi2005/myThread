package threadMature;

public class Demo6 {
    public static void main(String[] args) {
        /*
        出让线程
         */
        //创建线程
        Thread t1 = new myThread5();
        Thread t2 = new myThread5();
        //命名
        t1.setName("线程一");
        t2.setName("线程二");
        //启动线程
        t1.start();
        t2.start();
    }
}

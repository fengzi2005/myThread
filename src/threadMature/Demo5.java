package threadMature;

public class Demo5 {
    public static void main(String[] args) {
        //守护线程
        /*
        当其他非守护线程结束后 守护线程会尽快结束
         */
        //创建线程
        Thread t1 = new myThread4();
        Thread t2 = new myThread4();
        //命名
        t1.setName("线程一");
        t2.setName("线程二");
        //设置守护线程
        t2.setDaemon(true);
        //设置优先级
        t1.setPriority(7);
        //启动线程
        t1.start();
        t2.start();
    }
}

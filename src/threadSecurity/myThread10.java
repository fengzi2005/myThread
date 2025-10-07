package threadSecurity;

import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReentrantLock;

public class myThread10 extends Thread{
    //手动上锁
    //创建锁对象 创建Lock接口的实现类对象
    static Lock lock = new ReentrantLock();
    /*
    锁对象要唯一 程序入口出创建多个本类对象 所有要设置成静态
     */
    static int tacket = 0;

    @Override
    public void run() {
        while(true) {
            try {
                lock.lock();
                if (tacket == 100){
                    break;//不加finall 窗口一从这里跳出去后 其他两个线程被拦在第19行 线程不会结束
                }else {
                    tacket++;
                    sleep(1000L);
                    System.out.println(getName() +"正在卖第" + tacket + "张票" );
                }
            } catch (Exception e) {
                throw new RuntimeException(e);
            } finally {
                lock.unlock();
            }
        }
    }

    public myThread10() {
    }

    public myThread10(String name) {
        super(name);
    }
}

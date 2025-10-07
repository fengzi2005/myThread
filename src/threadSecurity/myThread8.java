package threadSecurity;

public class myThread8 implements Runnable{
    //同步代码块
    /*
    synchronized(锁对象) {
    }
    锁对象要唯一 次页能用this是因为程序入口处只创建了一个本类对象 也可以用当前类的字节码文件 当前类.class
    要写在循环里面 窗口一执行之后会关锁直到循环结束 否则就在一个窗口卖完了
     */
     int ticket = 0; //不用设置成静态的原因是程序入口只创建了一个本类对象
    @Override
    public void run() {
        while (true){
            synchronized (this){
                if (ticket == 100){
                    break;
                }else {
                    ticket++;
                    try {
                        Thread.sleep(100L);
                    } catch (InterruptedException e) {
                        throw new RuntimeException(e);
                    }
                    System.out.println(Thread.currentThread().getName() + "正在卖第" + ticket + "张票");
                    Thread.yield();
                }
            }
        }
    }
}

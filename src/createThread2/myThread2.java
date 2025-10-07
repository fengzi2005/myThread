package createThread2;

public class myThread2 implements Runnable{
    @Override
    public void run() {
        for (int i = 0; i < 10 ; i++) {
            /*
            Thread.currentThread()静态方法用于获取当前运行的线程
            因为myThread没有继承Thread所以不能直接调用getName()方法
             */
            try {
                Thread.sleep(1000L);
            } catch (InterruptedException e) {
                throw new RuntimeException(e);
            }
            System.out.println(Thread.currentThread().getName() + "@" + i);
            //线程默认的名字是Thread-X X从0开始计数
        }
    }
}

package comprehensiveDemo3;

public class myThread15 implements Runnable {
    //获取所有数字
    int i = 1;

    @Override
    public void run() {
        while (true) {
            synchronized (this) {
                if (i >= 100) break;
                if (i % 2 == 1) {
                    System.out.println(Thread.currentThread().getName() + "@" + i);
                    try {
                        wait(100L);
                    } catch (InterruptedException e) {
                        throw new RuntimeException(e);
                    }
                }
                i++;
            }
        }

    }
}

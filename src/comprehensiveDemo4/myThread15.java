package comprehensiveDemo4;

import java.util.Random;

public class myThread15 implements Runnable {
    //设置红包总额
    int acount = 100;
    //创建随机变量
    Random random = new Random();

    @Override
    public void run() {
        synchronized (this) {
            //判断是否还有余额
            if (acount == 0) {
                //红包被抢完 打印语句 结束线程
                try {
                    Thread.sleep(1000L);
                } catch (InterruptedException e) {
                    throw new RuntimeException(e);
                }
                System.out.println(Thread.currentThread().getName() + "没抢到");
            }else {
                int getAcount = random.nextInt(1,acount+1);
                acount -= getAcount;
                try {
                    Thread.sleep(1000L);
                } catch (InterruptedException e) {
                    throw new RuntimeException(e);
                }
                System.out.println(Thread.currentThread().getName() + "抢到了" + getAcount +"元");
            }
        }

    }
}

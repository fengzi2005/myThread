package blockingQueue;

import java.util.concurrent.ArrayBlockingQueue;

public class Foodie extends Thread {
    //吃货还能吃几碗
    static int cnt = 10;
    //阻塞队列
    ArrayBlockingQueue<String> abq;

    public Foodie(ArrayBlockingQueue<String> abq) {
        this.abq = abq;
    }

    public Foodie(String name, ArrayBlockingQueue<String> abq) {
        super(name);
        this.abq = abq;
    }

    @Override
    public void run() {
        while (true) {
            //判断吃货还能吃几碗
            if (cnt <= 0) {
                //吃不下了 线程结束
                break;
            } else {

            /*
            方法底层自带锁 所有不用自己传递锁对象
            方法底层会根据队列内是否有数据来作出相应调整
             */

                try {
                    //调用abq的take()方法 拿出数据
                    String take = abq.take();
                    /*
                    如果队列里无数据 则后续代码不执行
                     */
                    //数量--
                    cnt--; //cpu在此处后可能会被抢占 造成cnt < 0 所以判断 cnt <= 0
                    //打印语句
                    System.out.println("吃货正在吃第" + (10 - cnt) + "碗" + take + " 还能吃" + cnt + "碗");
                } catch (InterruptedException e) {
                    throw new RuntimeException(e);
                }


            }

        }
    }

}

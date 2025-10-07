package blockingQueue;

import java.util.concurrent.ArrayBlockingQueue;

public class Cook extends Thread {
    ArrayBlockingQueue abq;

    public Cook(ArrayBlockingQueue abq) {
        this.abq = abq;
    }

    public Cook(String name, ArrayBlockingQueue abq) {
        super(name);
        this.abq = abq;
    }

    @Override
    public void run() {
        while (true) {
            //判断还能吃几碗
            if (Foodie.cnt <= 0) {
                //吃不下了 线程结束
                break;
            } else {

                try {
                    //调用put()方法 向队列中放入数据
                    /*
                    如果队列里有数据 则后续代码不执行
                     */
                    abq.put("面条");
                    //打印语句
                    System.out.println("厨师做了一碗面条");
                } catch (InterruptedException e) {
                    throw new RuntimeException(e);
                }


            }
        }
    }
}

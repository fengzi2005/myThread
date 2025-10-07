package comprehensiveDemo1;

public class myThread13 implements Runnable{
    //定义一个变量用于记录剩余票
    int ticket = 100;
    @Override
    public void run() {
        while (true){
            synchronized (this){
                //判断是否还有票
                if (ticket == 0) {
                    //没有票了结束进程
                    break;
                }else {
                    try {
                        Thread.sleep(3000L);
                    } catch (InterruptedException e) {
                        throw new RuntimeException(e);
                    }
                    ticket--;
                    System.out.println(Thread.currentThread().getName() + "正在卖第" + (100 - ticket) + "张票 剩余" + ticket +"张");
                }
            }
        }
    }

}

package comprehensiveDemo2;

public class myThread14 implements Runnable{
    //用于记录剩余礼物数量的变量
    int cnt = 100;
    @Override
    public void run() {
        while (true){
            synchronized (this){
                //判断礼物数量是否小于10
                if(cnt < 10){
                    break;
                }else {
                    cnt--;
                    try {
                        Thread.sleep(100L);
                    } catch (InterruptedException e) {
                        throw new RuntimeException(e);
                    }
                    System.out.println(Thread.currentThread().getName() + "送出了1份礼物 剩余" + cnt + "份");
                }
            }
        }

    }
}

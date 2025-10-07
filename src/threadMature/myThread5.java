package threadMature;

public class myThread5 extends Thread{
    //出让线程/礼让线程
    /*
    会出让当前Cpu的执行权 各线程重新争夺 可以使各线程尽可能均匀运行
     */

    @Override
    public void run() {
        for (int i = 0; i < 20 ; i++) {
            System.out.println(getName() + "@" + i);
            Thread.yield();
        }
    }
}

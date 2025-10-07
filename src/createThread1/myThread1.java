package createThread1;

public class myThread1 extends Thread{
    //重写run方法
    @Override
    public void run() {
        for (int i = 0; i < 10 ; i++) {
            try {
                sleep(1000L);
            } catch (InterruptedException e) {
                throw new RuntimeException(e);
            }
            System.out.println(getName() + "@" + i);
        }

    }
    //重写构造方法

    public myThread1() {
        super();
    }

    public myThread1(String name) {
        super(name);
    }
}

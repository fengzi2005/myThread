package threadSecurity;

public class myThread9 extends Thread{
    //同步方法

    static int tacket = 0; //设置成静态让所有对象共享一叠票

    public myThread9(String name) {
        super(name);
    }

    public myThread9() {
    }

    @Override
    public void run() {
        while (true) {
            try {
                if (sell()) break;
            } catch (InterruptedException e) {
                throw new RuntimeException(e);
            }

        }

    }

    /*
    同步方法细节：
    会锁柱方法里面所有代码
    不能指定锁对象
    静态方法 锁对象是本类的字节码文件
    非静态方法 锁对象是本类的对象 (创建多个可能不唯一)
     */
    private static synchronized boolean sell() throws InterruptedException {
        if (tacket == 100){
            return true;
        }else {
            tacket++;
            Thread.sleep(1000L);
            System.out.println(Thread.currentThread().getName() + "在卖第" + tacket + "张票");
            Thread.yield();
        }
        return false;
    }
}

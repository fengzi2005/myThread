package threadMature;

public class Demo7 {
    public static void main(String[] args) throws InterruptedException {
        /*
    插入线程
     */
        //创建线程 命名 启动
        Thread t1 = new myThread5();
        t1.setName("线程一");
        t1.start();
        /*
        .join() 让当先线程插入到其他线程之前
        ****要在启动线程之后调用
         */
        t1.join();

        for (int i = 0; i < 10; i++) {
            System.out.println(Thread.currentThread().getName() + "@" +i);
        }
   }



}

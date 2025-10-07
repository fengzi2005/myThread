package waitAndWake;

public class Cook extends Thread{
    public Cook() {
    }

    public Cook(String name) {
        super(name);
    }



    @Override
    public void run() {
        while (true){
            synchronized (Desk.lock) {//同步代码块 获取锁的对象
                //判断吃货还能吃几碗
                if (Foodie.cnt == 0) {
                    //吃货吃不下了 线程结束
                    break;
                } else {
                    //判断桌子上有没有事物
                    if (Desk.foodFalg == 0) {
                        //桌子上没有事物
                        try {
                            sleep(1000l);
                        } catch (InterruptedException e) {
                            throw new RuntimeException(e);
                        }
                        //做一碗面条
                        System.out.println("厨师做了一碗面");
                        //桌子状态
                        Desk.foodFalg = 1;
                        //唤醒与锁相关的其他线程
                        Desk.lock.notifyAll();
                    }else {
                        //桌子上有事物
                        //等待
                        try {
                            Desk.lock.wait();//使得本线程等待并与锁绑定起来
                        } catch (InterruptedException e) {
                            throw new RuntimeException(e);
                        }
                    }
                }
            }

        }
    }
}

package waitAndWake;

public class Foodie extends Thread{
    public Foodie(String name) {
        super(name);
    }

    public Foodie() {
    }

    static int cnt = 10; //记录吃货还能吃几碗

    @Override
    public void run() {
        while (true) {
            synchronized (Desk.lock) { //同步代码块传入锁对象使得本类对象持有该锁
                //判断还能吃几碗
                if (cnt == 0) {
                    //吃不下了 线程结束
                    break;
                } else {
                    //还吃得下
                    //判断桌子上有没有食物
                    if (Desk.foodFalg == 0) {
                        //没有食物则等待
                        try {
                            Desk.lock.wait(); //使得本线程等待并与锁绑定起来
                        } catch (InterruptedException e) {
                            throw new RuntimeException(e);
                        }
                    } else {
                        //有食物
                        //吃掉食物
                        cnt--;
                        try {
                            sleep(1000L);
                        } catch (InterruptedException e) {
                            throw new RuntimeException(e);
                        }
                        System.out.println("吃货在吃第" + (10 - cnt) + "碗" + " 还能吃" + cnt + "碗");
                        //修改桌子状态
                        Desk.foodFalg = 0;
                        //唤醒与锁相关的其他线程
                        Desk.lock.notifyAll();
                    }
                }
            }
        }
    }
}

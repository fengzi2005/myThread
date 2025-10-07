package comprehensiveDemo4;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.Random;

public class myThread17 extends Thread{
    //创建静态变量记录剩余总金额 所有对象共享
    static double acount = 100;
    //创建随机变量获取随机数
    Random random = new Random();
    //设置红包个数
    static int cnt = 5;
    @Override
    public void run() {
        synchronized (myThread17.class) {
           if (acount == 0){
               //剩余0元
               try {
                   sleep(1000L);
               } catch (InterruptedException e) {
                   throw new RuntimeException(e);
               }
               System.out.println(Thread.currentThread().getName() + "没抢到");
           }else if (cnt == 1) {
                //剩余过小金额 直接算抢中者的金额
                try {
                    sleep(1000L);
                } catch (InterruptedException e) {
                    throw new RuntimeException(e);
                }
                System.out.println(Thread.currentThread().getName() + "抢到" + String.format("%.2f",acount) + "元");
            } else {
                //随机生成一个总金额以内的数
                double getacount = random.nextDouble(acount);
                //创建精确小数对象 用于四舍五入取两位小数
                BigDecimal bd = new BigDecimal(getacount);
                //设定规则 参数一：小数位数 参数二：舍入规则 (四舍五入)
                BigDecimal newBd = bd.setScale(2, RoundingMode.HALF_UP);
                double reslut = newBd.doubleValue();
                reslut = reslut > 0 ? reslut : 0.01;

                try {
                    sleep(1000L);
                } catch (InterruptedException e) {
                    throw new RuntimeException(e);
                }
                //打印结果
                System.out.println(Thread.currentThread().getName() + "抢到" + newBd + "元");
                //更新总金额 和红包个数
                acount -= newBd.doubleValue();
                cnt--;
            }
        }
    }

    public myThread17() {
    }

    public myThread17(String name) {
        super(name);
    }
}

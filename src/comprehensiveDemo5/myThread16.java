package comprehensiveDemo5;

import java.util.ArrayList;
import java.util.Collections;
import java.util.concurrent.Callable;
import java.util.function.Consumer;

public class myThread16 implements Callable<ArrayList<Integer>> {
    //创建奖池集合并初始化
    static ArrayList<Integer> bonusList = new ArrayList<>();
    static {
        Collections.addAll(bonusList,10,5,20,50,100,200,500,800,2,80,300,700);
    }

    @Override
    public ArrayList<Integer> call() throws Exception {
        //创建抽取到的奖品集合
        ArrayList<Integer> getBonusList = new ArrayList<>();
        /*
        线程开始后方法进线程栈 每个线程都会创建自己的获奖集合 并绑定
         */
        while (true){
            synchronized (myThread16.class){
                //判断还有无奖品
                if(bonusList.size() == 0){
                    //抽到奖项数量
                    int cnt = getBonusList.size();
                    //抽到最大奖项
                    Integer max = Collections.max(getBonusList);
                    //计算总和
                    int sum = getBonusList.stream().mapToInt(Integer::intValue).sum();
                    Thread.sleep(1000L);
                    System.out.println("抽奖结束 " + Thread.currentThread().getName() + "抽取到" + cnt + "个奖项 总计"
                            + sum + "元 其中最大奖项为" + max + "元" );
                    //结束进程
                    return getBonusList;
                }else {
                    //随机抽取一件奖品
                    Collections.shuffle(bonusList);
                    //从奖池中拿出奖品添加到得奖集合中
                    Integer getBonus = bonusList.remove(0);
                    getBonusList.add(getBonus);
                    Thread.sleep(1000L);
                    System.out.println(Thread.currentThread().getName() + "抽中" + getBonus + "元");
                }
            }
        }
    }
}

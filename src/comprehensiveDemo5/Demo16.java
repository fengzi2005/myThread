package comprehensiveDemo5;

import java.util.ArrayList;
import java.util.Collections;
import java.util.concurrent.Callable;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.FutureTask;

public class Demo16 {
    public static void main(String[] args) throws ExecutionException, InterruptedException {
        Callable callable1 = new myThread16();

        FutureTask<ArrayList<Integer>> ft1 = new FutureTask<>(callable1);
        FutureTask<ArrayList<Integer>> ft2 = new FutureTask<>(callable1);

        Thread t1 = new Thread(ft1,"奖盒一");
        Thread t2 = new Thread(ft2,"奖盒二");

        //开启线程
        t1.start();
        t2.start();
        /*//设置插入线程
        t1.join();
        t2.join();*/

        ArrayList<Integer> list1 = ft1.get();
        ArrayList<Integer> list2 = ft2.get();

        Integer max1 = Collections.max(list1);
        Integer max2 = Collections.max(list2);
        int max;
        String maxName;
        if (max1 > max2){
            max = max1;
            maxName = t1.getName();
        }else {
            max = max2;
            maxName = t2.getName();
        }

        Thread.sleep(1000L);
        System.out.println("此次抽奖" + maxName + "产生了最大奖项" + max +"元");
    }
}

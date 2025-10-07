package threadPool;

import java.util.concurrent.Callable;

public class myThread18 implements Callable<Integer> {
    @Override
    public Integer call() throws Exception {
        int sum = 0;
        for (int i = 0; i < 100000; i++) {
            for (int j = 0; j < 10000; j++) {
                sum += j;
            }

        }
        System.out.println(Thread.currentThread().getName() + "结果:" + sum);
        return sum;
    }
}

package createThread3;

import java.util.concurrent.Callable;

public class myThread3 implements Callable<Integer> {
    //泛型接口 填该方法返回值类型
    @Override
    public Integer call() throws Exception {
        int sum = 0;
        for (int i = 0; i < 10 ; i++) {
            sum += i;
        }
        return sum;
    }
}

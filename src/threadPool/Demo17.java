package threadPool;

import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

public class Demo17 {
    /*
    线程池：有任务自动创建线程 任务结束线程回收到线程池 但不停止 等待新的任务
     */

    /*
        利用Executors工具类 获取线程池对象
     */
    public static void main(String[] args) {
        //Executors.newCachedThreadPool()获取一个无限长度的线程池
        /*
        上线时int的最大值 但还没到电脑会先崩溃 所以认为是没有上限
         */
        ExecutorService pool1 = Executors.newCachedThreadPool();
        System.out.println("===============");

        //用submit()方法提交任务
        /*
        可以传递Runnable实现类
        可以传递Calable实现类
         */
        pool1.submit(new myThread17());
        pool1.submit(new myThread17());
        pool1.submit(new myThread17());
        //Executors.newFixedThreadPool(int size)获取一个有限长度的线程池
        /*
        有任务会创建线程 但最多创建size个 如果任务多就等待已创建的俩线程完成前面的任务后再完成新的任务
         */
        ExecutorService pool2 = Executors.newFixedThreadPool(2);
        //用submit()方法提交任务
        pool2.submit(new myThread17());
        pool2.submit(new myThread17());
        pool2.submit(new myThread17());
        pool2.submit(new myThread17());

    }
}

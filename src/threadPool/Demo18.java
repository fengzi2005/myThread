package threadPool;

import java.util.concurrent.*;

public class Demo18 {
    public static void main(String[] args) throws ExecutionException, InterruptedException {
        /*
        自定义线程池
        创建ThreadPoolExecutor对象
        构造方法七个参数：
        1.核心线程数 int
        2.最大线程数(核心线程＋临时线程) int 要大于等于核心线程数
        3.临时线程空闲事件值 int
        4.临时线程空闲时间单位 用TimeUnit工具类获取事件单位
        5.任务队列(阻塞队列) 可传递一个ArrayBlockingQueue 或 LinkedBlockingDeque 对象
        6.创建线程工厂 传递一个默认的线程工厂  Executors.defaultThreadFactory()
        7.拒绝策略 (当核心线程 临时线程都满负荷 且阻塞队列满时还有新任务会触发)
        创建一个ThreadPoolExecutor的内部类的对象
        ThreadPoolExecutor.AbortPolicy 丢弃任务并抛出异常
        ThreadPoolExecutor.DiscardPolicy 丢弃任务但不抛出异常 (不推荐)
        ThreadPoolExecutor.DiscardOldestPolicy 丢弃(已)等待最久的任务 也就是任务队列的第一个
        ThreadPoolExecutor.CallerRunsPolicy 绕过线程池直接执行run()方法
         */
        /*
          刚开始提交任务 创建核心线程
          提交任务数超过核心线程数 则进入任务队列
          任务队列满且有新任务 创建临时线程执行新任务
          临时线程数满且有新任务 执行拒绝策略
         */
        /*
        线程池定义多长合适：
        Cpu密集型(数据读取少计算多): 最大并行数＋1
        IO密集型 (数据读取多计算少): 最大并行数·cpu利用率·[(cpu计算时长＋cpu等待时长)/cpu计算时长]
        []内数值可以用 thread dump(一款工具)测试到
        最大并行数可通过 得到 Runtime.getRuntime().availableProcessors()
        Runtime.getRuntime() 可得到当前的运行环境
         */
        ThreadPoolExecutor myPool = new ThreadPoolExecutor(
                3,
                6,
                60,
                TimeUnit.SECONDS,
                new ArrayBlockingQueue<>(3),
                Executors.defaultThreadFactory(),
                new ThreadPoolExecutor.AbortPolicy());

        Future<Integer> result1 = myPool.submit(new myThread18());
        //System.out.println(result1.get());
        Future<Integer> result2 = myPool.submit(new myThread18());
        //System.out.println(result2.get());
        Future<Integer> result3 = myPool.submit(new myThread18());
        //System.out.println(result3.get());
        Future<Integer> result4 = myPool.submit(new myThread18());
        //System.out.println(result4.get());
        Future<Integer> result5 = myPool.submit(new myThread18());
        //System.out.println(result5.get());
        Future<Integer> result6 = myPool.submit(new myThread18());
        //System.out.println(result6.get());
        Future<Integer> result7 = myPool.submit(new myThread18());
        //System.out.println(result7.get());
        Future<Integer> result8 = myPool.submit(new myThread18());
        //System.out.println(result8.get());

        //提交八个任务会创建3个核心线程 2个临时线程
        System.out.println("最大并行数:" + Runtime.getRuntime().availableProcessors());
    }
}

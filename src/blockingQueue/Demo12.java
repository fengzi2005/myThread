package blockingQueue;

import java.util.concurrent.ArrayBlockingQueue;

public class Demo12 {
    public static void main(String[] args) {
        //利用阻塞队列完成(等待唤醒机制)生产者与消费者
        /*
        阻塞队列的继承结构
        实现了四个接口：
        1.Iterable 可用迭代器遍历
        2.Collection 单列集合
        3.Queue 队列
        4.BlockingQueue 阻塞队列
        阻塞队列的实现类
        ArrayBlockingQueue 底层是数组的阻塞队列 有界
        LinkBlockingQueue 底层是链表的阻塞队列 最长长度为int的最大值
         */
        //创建阻塞队列对象
        ArrayBlockingQueue<String> abq = new ArrayBlockingQueue<>(1);
        /*泛型填队列中要放入的数据类型
         构造方法参数传入 队列的大小
         */
        //创建线程
        Thread t1 = new Cook(abq);
        Thread t2 = new Foodie(abq);
        //开启线程
        t1.start();
        t2.start();

        /*
        阻塞队列调用put和get方法时会根据队列内是否有数据 让线程作出相应的等待或 唤醒线程
        类似Demo11中厨师类和吃货类的判断逻辑
        并且底层通过Lock实现类手动上锁 所有不要自己在外面加锁 否则嵌套容易死锁
        **因为锁只在take() 和 put()方法内 所有其他语句执行过程可能互相抢占Cpu导致语句输出顺序改变 但数据结构不变

         */
    }
}

package createThread3;

import java.util.concurrent.*;

public class Demo3 {
    /*
    多线程实现方式三：
    1.实现Callable类 重写call()方法 创建Callable的实现类对象
    2.将Callable的实现类对象传递给Future类的对象(用于管理多线程运行结果)
    3.将FutureTask对象传递给Thread构造方法
    4.启动线程
    好处：可以获取多线程运行的返回值
     */
    public static void main(String[] args) throws Exception {
        Callable callable = new myThread3();
        //泛型填方法返回值类型
        FutureTask<Integer> ft = new FutureTask<>(callable);
        //创建线程
        Thread t1 = new Thread(ft);
        //给线程命名
        t1.setName("线程一");
        //启动线程
        t1.start();
        System.out.println(ft.get());

    }
}

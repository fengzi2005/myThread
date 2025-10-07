package waitAndWake;

import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReentrantLock;

public class Desk {
    //桌子上有无食物
    static int foodFalg = 0;
    //创建一个共用锁
    static Lock lock = new ReentrantLock();
}

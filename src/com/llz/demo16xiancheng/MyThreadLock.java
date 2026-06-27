package com.llz.demo16xiancheng;

import java.util.concurrent.locks.ReentrantLock;

public class MyThreadLock extends Thread {
    static int ticket = 0;

    static ReentrantLock lock = new ReentrantLock();

    @Override
    public void run() {
        while (true) {
            //同步代码块
            //synchronized (MyThreadCinema.class) { //表示字节码文件对象，一定是唯一的
            lock.lock();
            try {
                if (ticket < 100) {
                    Thread.sleep(10);
                    ticket++;
                    System.out.println(getName() + "正在卖第" + ticket + "张票");
                } else {
                    break;
                }
            } catch (InterruptedException e) {
                throw new RuntimeException(e);
            } finally {
                lock.unlock();
            }
            // }
        }
    }
}

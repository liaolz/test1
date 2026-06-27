package com.llz.demo16xiancheng;

public class MyRun implements Runnable {
    @Override
    public void run() {
        //书写线程要执行的方法
        for (int i = 0; i < 5; i++) {
            //获取当前线程的对象
            //Thread t = Thread.currentThread();
            System.out.println(Thread.currentThread().getName()+"l");
        }
    }
}

package com.llz.demo16xiancheng;

public class MyThread extends Thread {
    public MyThread() {
    }

    public MyThread(String name) {
        super(name);
    }

    @Override
    public void run() {
        //书写线程要执行的方法
        for (int i = 0; i < 10; i++) {
            System.out.println(getName()+"&l");
        }
    }
}

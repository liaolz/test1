package com.llz.demo16xiancheng;

public class Foodie extends Thread {
    @Override
    public void run() {
        /*
         *  1.循环
         *  2.同步代码块
         *  3.判断共享数据是否到了末尾，到了末尾，没有到末尾
         * */

        while (true) {
            synchronized (Desk.lock) {
                if (Desk.count == 0) {
                    break;
                } else {
                    //先判断桌子上是否有食物
                    if (Desk.foodFlag == 0) {
                        //没有就等待
                        try {
                            Desk.lock.wait();//让当前线程跟锁进行绑定
                        } catch (InterruptedException e) {
                            throw new RuntimeException(e);
                        }
                    } else {
                        //吃的总数减一
                        Desk.count--;
                        //有就开吃
                        System.out.println("吃货还能吃" + Desk.count + "碗");
                        //吃完后唤醒生产者
                        Desk.lock.notifyAll();
                        //修改桌子的状态
                        Desk.foodFlag = 0;
                    }

                }
            }
        }
    }
}

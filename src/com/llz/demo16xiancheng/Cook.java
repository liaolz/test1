package com.llz.demo16xiancheng;

public class Cook extends Thread {
    @Override
    public void run() {
        /*
         *  1.循环
         *  2.同步代码块
         *  3.判断共享数据是否到了末尾，到了末尾，没有到末尾
         * */

        while (true) {
            synchronized (Desk.lock) {
                if(Desk.count==0){
                    break;
                }else{
                    //先判断桌子上是否有食物
                    if(Desk.foodFlag==1){
                        //有就等待
                        try {
                            Desk.lock.wait();
                        } catch (InterruptedException e) {
                            throw new RuntimeException(e);
                        }
                    }else{
                        //没有就制作
                        System.out.println("厨师做了一碗面条");
                        //修改座子上食物的状态
                        Desk.foodFlag=1;
                        //唤醒消费者
                        Desk.lock.notifyAll();
                    }
                }
            }
        }
    }
}

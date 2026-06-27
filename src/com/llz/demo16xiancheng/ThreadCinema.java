package com.llz.demo16xiancheng;

public class ThreadCinema extends Thread {
    //表示初始票数
    static int ticket =1000;

    @Override
    public void run() {
        //循环
        while (true) {
            //同步代码块
            synchronized (ThreadCinema.class) {
                if(ticket<=0){
                    break;
                }else{
                    ticket--;
                    System.out.println(getName()+"卖出了一张票，还剩下"+ticket+"张票");
                    try {
                        Thread.sleep(1);
                    } catch (InterruptedException e) {
                        throw new RuntimeException(e);
                    }
                }
            }
        }
    }
}

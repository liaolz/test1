package com.llz.demo16xiancheng;

public class MyThreadCinema extends Thread {
    static int ticket=0;

    //锁对象随便什么对象都可以，但一定要是唯一的
    //static Object lock=new Object();

    @Override
    public void run() {
        while(true){
            //同步代码块
            synchronized (MyThreadCinema.class) { //表示字节码文件对象，一定是唯一的
                if(ticket<100){
                    try {
                        Thread.sleep(100);
                    } catch (InterruptedException e) {
                        throw new RuntimeException(e);
                    }
                    ticket++;
                    System.out.println(getName()+"正在卖第"+ticket+"张票");
                }else{
                    break;
                }
            }
        }
    }
}

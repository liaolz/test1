package com.llz.demo16xiancheng;

public class test182 {
    public static void main(String[] args) throws InterruptedException {
        //线程的成员方法

        //setName:如果不给线程设置名字，也会有默认名字：Thread-X（x是序号，从0开始）
        //也可以在创建对象的时候，设置名字,但是类需要写构造方法
        MyThread t1=new MyThread("奇门1");
        MyThread t2=new MyThread("奇门2");

        //t1.start();
        //t2.start();

        //那条线程执行这个方法，获取的就是那条线程的对象
        //Jvm虚拟机启动后，会自动启动多条线程，其中有一条是main线程，就是去调用main方法
        Thread t = Thread.currentThread();
        //System.out.println(t.getName());//main

        //休眠方法：哪一条线程执行到这里，那么哪一条线程就会在这里停留对应时间，方法参数是毫秒
        //Thread.sleep(1000);

        //线程的优先级
        //调度：抢占式调度（随机）  非抢占式调度

        //System.out.println(t1.getPriority());//5
        //System.out.println(t2.getPriority());//5
        //System.out.println(t.getPriority());//5

        //设置优先级
        //t1.setPriority(1);
        //t2.setPriority(10);


        //守护线程
        MyThread2 t3=new MyThread2();
        t3.setName("京门");
        //将t3设置为守护线程，当非守护线程执行完毕之后，守护线程会陆续结束，不会执行完毕，没必要继续执行
        t3.setDaemon(true);
        //t1.start();
        //t3.start();

        //出让线程（礼让线程）  yield()
        //静态方法，出让cpu的执行权，重新抢夺，尽可能均匀

        //插入线程（插队线程） join
        //把t1线程插到前面，执行完t1线程之后才会执行其他线程
        //t1.join();



    }
}

package com.llz.demo16xiancheng;

import java.util.concurrent.ArrayBlockingQueue;

public class test184 {
    public static void main(String[] args) {
        //Lock锁：可以手动上锁，手动释放锁
        //Lock是一个接口，用实现类ReentrantLock实例化
        MyThreadLock t1=new MyThreadLock();
        MyThreadLock t2=new MyThreadLock();
        MyThreadLock t3=new MyThreadLock();

        t1.setName("窗口1");
        t2.setName("窗口2");
        t3.setName("窗口3");

//        t1.start();
//        t2.start();
//        t3.start();

        //死锁:不要嵌套写锁

        //生产者，消费者（等待唤醒机制）wait notify notifyAll
        //生产数据
        //消费数据
        Cook c=new Cook();
        Foodie f=new Foodie();

        c.setName("厨师");
        f.setName("吃货");

        //开启线程
//        c.start();
//        f.start();

        //第二种实现方式：阻塞队列方式实现  put  take
        //put数据时，放满。take数据时，取不到，都叫阻塞
        //put和take中都有锁，不用再创建锁
        //接口：Iterable  Collection  Queue  BlockingQueue
        //实现类： ArrayBlockingQueue  LinkedBlockingQueue
        //ArrayBlockingQueue：底层是数组，有界
        //LinkedBlockingQueue：底层是链表，无界，最大值是int的最大值

        //生产者和消费者必须要使用同一个阻塞队列,因此定义在main中
        ArrayBlockingQueue<String> queue=new ArrayBlockingQueue<>(1);

        Cook2 c2=new Cook2(queue);
        Foodie2 f2=new Foodie2(queue);

//        c2.start();
//        f2.start();


    }
}

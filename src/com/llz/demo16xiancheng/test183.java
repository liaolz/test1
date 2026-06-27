package com.llz.demo16xiancheng;

public class test183 {
    public static void main(String[] args) {
        //线程的生命周期：
        //创建线程对象 -> 有执行资格，没有执行权（抢夺cpu的执行权）  <->  有执行资格，有执行权 ->线程结束
        //遇到sleep或者其他阻塞式方法，会没有执行资格，没有执行权
        //新建   就绪（start方法）   （运行）  死亡   阻塞  等待   计时等待


        //模拟电影院买票，三个窗口，100张票
        MyThreadCinema t1 = new MyThreadCinema();
        MyThreadCinema t2 = new MyThreadCinema();
        MyThreadCinema t3 = new MyThreadCinema();

        t1.setName("窗口1");
        t2.setName("窗口2");
        t3.setName("窗口3");

//        t1.start();
//        t2.start();
//        t3.start();

        //会出现问题： 1.相同的票出现了多次
        //2.出现了超出范围的票
        //线程执行会有随机性

        //解决：把操作共享数据的代码锁起来,同步代码块
        //synchronized关键字
        //1.锁默认打开，有一个线程进去，锁自动关闭
        //2.里面的所有代码全部执行完毕，线程出来，锁自动打开
        //锁对象随便什么对象都可以，但一定要是唯一的

        //同步方法，把synchronized写在返回值类型前面
        //1.同步方法是锁住方法里面的代码
        //2.锁对象不能自己指定：
        //非静态：this，当前方法的调用者
        //静态：当前类的字节码文件对象

        MyRunnable mr=new MyRunnable();
        Thread t4=new Thread(mr);
        Thread t5=new Thread(mr);
        Thread t6=new Thread(mr);
        t4.setName("窗口4");
        t5.setName("窗口5");
        t6.setName("窗口6");
//        t4.start();
//        t5.start();
//        t6.start();

        //StringBuilder
        //StringBuffer:每个都有synchronized


    }
}

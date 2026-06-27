package com.llz.demo16xiancheng;

import java.util.concurrent.ExecutionException;
import java.util.concurrent.FutureTask;

public class test181 {
    public static void main(String[] args) throws ExecutionException, InterruptedException {
        //多线程：  线程：是操作系统能够进行运算调度的最小单元，被包含在进程中，是进程的实际运作单位
        //进程：程序的基本执行实体


        //并发、并行
        //并发：在同一时刻，有多个指令在单个cpu上交替执行
        //并行：在同一时刻，有多个指令在多个cpu上同时执行，  2核4线程，4核...

        //实现方式
        //1.继承Thread类的方式进行实现
        //1.先创建一个类继承Thread 2.重写run方法  3.创建子类的对象，并启动线程
        MyThread t1 = new MyThread();
        MyThread t2 = new MyThread();
        t1.setName("线程1");
        t2.setName("线程2");
        //t1.start();
        //t2.start();

        //2.实现Runnable接口的方式进行实现
        //1.先定义一个类实现Runnable接口  2.重写run方法  3.创建子类对象 4.创建Thread类对象，开启线程
        MyRun mr = new MyRun();

        Thread t3=new Thread(mr);
        Thread t4=new Thread(mr);
        t3.setName("线程1");
        t4.setName("线程2");
        //t4.start();
        //t3.start();

        //3.利用Callable接口和Future接口方法实现
        //可以获取多线程运行的结果
        //1.创建一个类实现Callable接口  2.重写call方法（有返回值，表示多线程运行的结果）
        // 3.创建自己类对象（表示多线程要执行的任务）  4.创建FutureTask的对象（作用管理多线程运行的结果）  5.创建线程对象，并启动
        MyCallable mc=new MyCallable();
        //4.创建FutureTask的对象（作用管理多线程运行的结果）
        FutureTask<Integer> ft=new FutureTask<>(mc);
        Thread t5=new Thread(ft);
        t5.start();
        Integer result = ft.get();
        System.out.println(result);


        //第三种方法可以获取线程运行的结果
        //第一种方法可以直接使用Thread中的方法，但无法继承其他类
        //第二种可以继承其他类，但比较复杂


    }
}

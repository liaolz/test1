package com.llz.demo16xiancheng;

import java.util.concurrent.*;

public class test188 {
    public static void main(String[] args) throws InterruptedException {
        //用到线程的时候就创建   用完之后线程消失
        //线程池
        //创建一个池子
        //提交任务时，池子会创建新的线程对象，任务执行完毕，线程归还给池子，下回再提交任务时，不需要创建新的线程，直接复用已有的
        //但是如果提交任务时，赤字没有空闲的线程，也无法创建新的线程，任务就需要排队

        //Executors,创建线程池的工具类
        //ExecutorService pool1 = Executors.newCachedThreadPool();
//        ExecutorService pool1 = Executors.newFixedThreadPool(3);
//
//        pool1.submit(new MyRun());
//        //Thread.sleep(1000);
//        pool1.submit(new MyRun());
//        //Thread.sleep(1000);
//        pool1.submit(new MyRun());
//        //Thread.sleep(1000);
//        pool1.submit(new MyRun());
//        //Thread.sleep(1000);
//
//        //pool1.shutdown();


        //自定义线程池
        //ThreadPoolExecutor
        //核心线程数量（不能小于0）  线程池中最大线程的数量（不能小于等于0，最大数量>核心线程数量）
        // 空闲时间（值）(不能小于0)  空闲时间（单位）（用TimeUnit指定）
        // 阻塞队列  创建线程的方式  要执行的任务过多时的解决方案 （都不能为null）
        //当创建了线程池之后，有任务，回先使用核心线程，然后是排队等待（最大队列数量）,然后是临时线程，后面的线程就会触发任务拒绝策略
        //ThreadPoolExecutor.AbortPolicy：丢弃任务并抛出RejectedExecutionException异常

        ThreadPoolExecutor pool=new ThreadPoolExecutor(
                3,  //核心线程数量
                6,  //最大线程数量，大于核心线程数量
                60, //空闲线程最大存活时间
                TimeUnit.SECONDS, //时间单位
                new ArrayBlockingQueue<>(3), //任务队列
                Executors.defaultThreadFactory(), //创建线程工厂
                new ThreadPoolExecutor.AbortPolicy() //任务的拒绝策略
        );

        pool.submit(new MyRun());

        //线程池多大合适  最大并行数：线程数，8核16线程
        //cpu密集型运算：   最大并行数+1
        //IO密集型：读取数据库操作多   最大并行数 * 期望cpu利用率 *  总时间（cpu运行时间+等待时间）/ cpu计算时间




    }
}

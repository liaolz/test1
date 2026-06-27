package com.llz.demo16xiancheng;

import java.util.ArrayList;
import java.util.Collections;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Future;
import java.util.concurrent.FutureTask;

public class test187 {
    public static void main(String[] args) throws ExecutionException, InterruptedException {
        //有一个抽奖池，该奖池中存放了金额：10，5，20，50，100，200，500，800，2，80，300，700
        //创建两个抽奖箱，随机抽取并打印，：抽奖箱1又产生了一个10元大奖

        ArrayList<Integer> list = new ArrayList<>();
        Collections.addAll(list, 10, 5, 20, 50, 100, 200, 500, 800, 2, 80, 300, 700);

//        Jackpot t1=new Jackpot(list);
//        Jackpot t2=new Jackpot(list);
//
//        t1.setName("抽奖箱一");
//        t2.setName("抽奖箱二");
//
//        t1.start();
//        t2.start();




        //在上一体的基础上：每次抽的过程不打印，抽完时一次性打印
        //打印结果：在此次抽奖过程中，抽奖箱一总共产生了6各奖项，分别为：10，20，100，500，2，300最高奖项为300元，总计额为932元
        //在此次抽奖过程中，抽奖箱二总共产生了6各奖项，分别为：5，50，200，800，80，700最高奖项为800元，总计额为1835元

//        Jackpot2 t1 = new Jackpot2(list);
//        Jackpot2 t2 = new Jackpot2(list);
//
//        t1.setName("抽奖箱一");
//        t2.setName("抽奖箱二");
//
//        t1.start();
//        t2.start();




        //在上面的基础上，再打印：在此次抽奖过程中，抽奖箱二产生了最大奖项，该奖项金额是800元
        //核心：获取抽奖的最大值（看成是线程运行的结果）

        //创建多线程要运行的参数对象
        JackpotCallable mc = new JackpotCallable(list);

        //创建多线程运行结果的管理者
        //线程一
        FutureTask<Integer> ft1 = new FutureTask<>(mc);
        //线程二
        FutureTask<Integer> ft2 = new FutureTask<>(mc);

        //创建线程对象
        Thread t1 = new Thread(ft1);
        Thread t2 = new Thread(ft2);

        t1.setName("抽奖箱一");
        t2.setName("抽奖箱二");

        t1.start();
        t2.start();

        Integer max1 = ft1.get();
        Integer max2 = ft2.get();

        if (max1 > max2) {
            System.out.println(t1.getName() + "产生了最大奖项，该奖项金额是" + max1 + "元");
        } else {
            System.out.println(t2.getName() + "产生了最大奖项，该奖项金额是" + max2 + "元");
        }


    }
}

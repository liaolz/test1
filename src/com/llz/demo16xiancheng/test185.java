package com.llz.demo16xiancheng;

public class test185 {
    public static void main(String[] args) {
        //一共有1000张票，在两个窗口领取，每次领取3000毫秒，用多线程模拟，并打印剩余电影票的数量

//        ThreadCinema t1=new ThreadCinema();
//        ThreadCinema t2=new ThreadCinema();
//
//        t1.setName("窗口一");
//        t2.setName("窗口二");
//
//        t1.start();
//        t2.start();


        //有100份礼品，两人同时发放，当剩下的礼品小于10份时，不在送出，要求将线程的名字和剩余数量打印出来

//        Gift g1 = new Gift();
//        Gift g2 = new Gift();
//
//        g1.setName("第一个人");
//        g2.setName("第二个人");
//
//        g1.start();
//        g2.start();

        //同时开启两个线程，共同获取1~100之间的所有数字，将所有奇数输出

        Number t1 = new Number();
        Number t2 = new Number();

        t1.setName("第一个");
        t2.setName("第二个");

        t1.start();
        t2.start();

    }
}

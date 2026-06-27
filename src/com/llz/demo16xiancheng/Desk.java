package com.llz.demo16xiancheng;

public class Desk {
    /*
    *      作用：控制生产者和消费者的执行
    *
    * */

    //是否生产者工作： 0：没有食物，工作  1：有食物，不工作，等待
    public static int foodFlag=0;

    //表示总个数
    public static int count=10;

    //表示锁对象
    public static Object lock=new Object();

}

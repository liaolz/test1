package com.llz.demo8API;

import java.util.Date;
import java.util.Random;

public class test73 {
    public static void main(String[] args) {
        //时间类
        Date d1 = new Date();
        System.out.println(d1);

        //距离时间原点多少毫秒
        Date d2 = new Date(0L);
        System.out.println(d2);

        //修改时间
        d2.setTime(1000L);
        System.out.println(d2);

        //获取当前时间毫秒值
        long time1 = d2.getTime();
        System.out.println(time1);
        extracted();

        //比较两个时间向后
        Random r = new Random();

        Date d3 = new Date(Math.abs(r.nextInt()));
        Date d4 = new Date(Math.abs(r.nextInt()));
        Long time2 = d3.getTime();
        Long time3 = d4.getTime();

        if (time2 > time3) {
            System.out.println("第一个时间在后面，第二个时间在前面");
        } else if (time2 < time3) {
            System.out.println("第二个时间在后面，第一个时间在前面");
        } else {
            System.out.println("两个时间一样大");
        }

    }

    //打印时间原点开始一年之后的时间
    private static void extracted() {
        //创建一个对象表示时间原点
        Date d = new Date(0L);
        //获取时间原点的毫秒值
        Long time = d.getTime();
        //获取一年后的毫秒值
        time = time + 1000L * 60 * 60 * 24 * 365;
        //把计算好的时间毫秒值在设置回去
        d.setTime(time);
        System.out.println(d);
    }
}

package com.llz.demo8API;

import java.time.Instant;
import java.time.ZoneId;
import java.time.ZonedDateTime;
import java.util.Set;

public class test77 {
    public static void main(String[] args) {
        //JDK7:代码比较麻烦  JDK8：简单，

        //ZoneId类
        //获取所有时区的名字
        ZoneId zoneId = ZoneId.of("Asia/Shanghai");
        Set<String> zoneIds = ZoneId.getAvailableZoneIds();
        System.out.println(zoneIds.size());//603
        System.out.println(zoneIds);

        //获取当前系统的默认时区
        ZoneId zoneId1 = ZoneId.systemDefault();
        System.out.println(zoneId1);//Asia/Shanghai

        //获取指定的时区
        ZoneId zoneId2 = ZoneId.of("America/Marigot");//没有指定时区就会报错
        System.out.println(zoneId2);



        //Instant时间戳
        //当前标准时间，不带时区  静态
        Instant instant1 = Instant.now();
        System.out.println(instant1);

        //根据指定的秒/毫秒/纳秒，获取指定Instant对象 静态
        Instant instant2 = Instant.ofEpochMilli(0L);
        System.out.println(instant2);//1970-01-01T00:00:00Z

        Instant instant3 = Instant.ofEpochSecond(1L);
        System.out.println(instant3);//1970-01-01T00:00:01Z

        Instant instant4 = Instant.ofEpochSecond(1L, 1000000000L);
        System.out.println(instant4);//1970-01-01T00:00:02Z

        //指定时区
        ZonedDateTime timme = Instant.now().atZone(ZoneId.of("Asia/Shanghai"));
        System.out.println(timme);

        //isXxx  判断
        //判断时间，isAfter  isBefore
        Instant instant5 = Instant.ofEpochMilli(0L);
        Instant instant6 = Instant.ofEpochSecond(1000L);

        boolean result =instant5.isBefore(instant6);
        System.out.println(result);

        //减少时间系列
        Instant instant7 = Instant.ofEpochMilli(5201314L);
        System.out.println(instant7);//1970-01-01T01:26:41.314Z

        Instant instant8 = instant7.minusSeconds(1);
        System.out.println(instant8);


        //ZoneDateTime
        //获取当前时间对象（带时区）
        ZonedDateTime now= ZonedDateTime.now();
        System.out.println(now);//2025-12-20T16:21:46.107945600+08:00[Asia/Shanghai]

        //获取指定时间的事件对象（带时区）
        ZonedDateTime time1=ZonedDateTime.of(2025,12,30,
                16,24,50,0,ZoneId.of("Asia/Shanghai"));
        System.out.println(time1);

        //通过Instant+时区的方式获取指定时间对象
        Instant instant9=Instant.ofEpochMilli(0L);
        ZoneId zoneId3 = ZoneId.of("Asia/Shanghai");
        ZonedDateTime time2 = ZonedDateTime.ofInstant(instant9, zoneId3);
        System.out.println(time2);

        //withXxx 修改时间系列的方法
        //减少时间 minus
        //增加时间 plus

        //JDK8之后的事件对象是不可变的，改变了是创建了新的对象

    }
}

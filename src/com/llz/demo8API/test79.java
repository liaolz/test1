package com.llz.demo8API;

import java.time.*;

public class test79 {
    public static void main(String[] args) {
        //日历类
        //LocalDate，包含年月日
        //获取当前时间的日历对象
        LocalDate nowDate = LocalDate.now();
        System.out.println("今天的日期"+nowDate);

        //获取指定时间的日历对象
        LocalDate ldDate=LocalDate.of(2024,6,1);
        System.out.println("指定日期"+ldDate);

        //获取日历中的每一个属性   get系列
        //年
        int year=ldDate.getYear();
        System.out.println("年"+year);
        //月
        Month month1=ldDate.getMonth();
        System.out.println("月"+month1);//JUNE
        System.out.println("月"+month1.getValue());//6

        int month2=ldDate.getMonthValue();
        System.out.println("月"+month2);

        //日
        int day=ldDate.getDayOfMonth();
        System.out.println("日"+day);

        //with 修改     不会修改原来对象的内容，会创建一个新的对象
        //minus 减少
        //plus 增加

        //判断是否是生日
        LocalDate birDate=LocalDate.of(2000,1,1);
        LocalDate nowDate1=LocalDate.now();

        MonthDay birMd=MonthDay.of(birDate.getMonth(),birDate.getDayOfMonth());
        MonthDay nowMd=MonthDay.from(nowDate1);




        //LocalTime  包含时分秒
        LocalTime nowTime1=LocalTime.now();
        System.out.println("今天的时间"+nowTime1);
        //get获取  with修改 minus减少 plus增加 is判断



        //LocalDateTime  包含年月日时分秒
        LocalDateTime nowDateTime1=LocalDateTime.now();


    }
}

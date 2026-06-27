package com.llz.demo8API;

import java.time.LocalDate;
import java.util.Calendar;

public class test86 {
    public static void main(String[] args) {
        //判断一个年份是不是闰年
        //JDK7
        Calendar c1=Calendar.getInstance();
        c1.set(2000,2,1);//月份的范围0~11
        //把日历往前减一天
        c1.add(Calendar.DAY_OF_MONTH,1);
        //看当前时间是28号还是29号
        int day1=c1.get(Calendar.DAY_OF_MONTH);

        Calendar c2=Calendar.getInstance();
        c2.set(2001,0,1);
        //往前减一天
        c2.add(Calendar.DAY_OF_MONTH,1);
        //判断是365天还是366天
        int day2=c2.get(Calendar.DAY_OF_YEAR);


        //JDK8
        LocalDate ld1=LocalDate.of(2000,3,1);
        //把时间往前减一天
        LocalDate ld2 = ld1.minusDays(day1);
        //获取这一天是一个月的几号
        int day3 = ld2.getDayOfMonth();

        //直接判断
        ld1.isLeapYear();

    }
}

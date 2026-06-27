package com.llz.demo8API;

import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.time.LocalDate;
import java.time.temporal.ChronoUnit;
import java.util.Date;

public class test85 {
    public static void main(String[] args) throws ParseException {
        //分别用JDK7,8来计算活了多久

        //JDK7
        //先获取出生年月日的毫秒值
        String birthday = "2000年1月1日";
        SimpleDateFormat sdf = new SimpleDateFormat("yyyy年MM月dd日");
        Date date = sdf.parse(birthday);
        long birthdayTime = date.getTime();
        //获取当前时间的毫秒值
        long todayTime = System.currentTimeMillis();
        //计算间隔了多少天
        long timeDiff = todayTime - birthdayTime;
        System.out.println(timeDiff / 1000 / 60 / 60 / 24);


        //JDK8
//        Period侧重于计算几年几月几天
//        Duration侧重于计算分钟和秒
        LocalDate today = LocalDate.now();
        LocalDate bir = LocalDate.of(2000, 1, 1);
        long days = ChronoUnit.DAYS.between(bir, today);
        System.out.println(days);


    }
}

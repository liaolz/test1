package com.llz.demo8API;

import java.time.Duration;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.Period;
import java.time.temporal.ChronoUnit;

public class test80 {
    public static void main(String[] args) {
        //工具类
        //Duration,时间间隔 秒 纳秒
        //Period,时间间隔 年月日
        //ChronoUnit 时间间隔 年月日时分秒

        LocalDate today1 = LocalDate.now();
        System.out.println(today1);

        LocalDate birthDate1 = LocalDate.of(2000, 1, 1);
        System.out.println(birthDate1);

        Period period = Period.between(birthDate1, today1);//第二个参数减第一个参数
        System.out.println("相差的时间间隔是" + period);
        System.out.println("相差了" + period.getYears() + "年");
        System.out.println(period.toTotalMonths());//311,总共相差的月数


        LocalDateTime birthDate2 = LocalDateTime.of(2000, 1, 1,0,0,0);
        System.out.println(birthDate2);
        LocalDateTime today2 = LocalDateTime.now();
        System.out.println(today2);
        Duration duration = Duration.between(birthDate2, today2);
        System.out.println("相差的时间间隔是" + duration);//PT227677H33M10.3808309S
        System.out.println("-----------------");

        System.out.println(duration.toDays());  //相隔的天数;
        System.out.println(duration.toHours());  //相隔的小时差


        LocalDateTime today3 = LocalDateTime.now();
        LocalDateTime birthDate3 = LocalDateTime.of(2000, 1, 1,0,0,0);

        System.out.println("相差的年数"+ChronoUnit.YEARS.between(birthDate3, today3));
        System.out.println("相差的月数"+ChronoUnit.MONTHS.between(birthDate3, today3));

    }
}

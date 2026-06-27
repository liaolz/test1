package com.llz.demo8API;

import java.time.Instant;
import java.time.ZoneId;
import java.time.ZonedDateTime;
import java.time.format.DateTimeFormatter;

public class test78 {
    public static void main(String[] args) {
        //日期格式化类，近似于SimpleDateFormat类
        //DateTimeFormatter类
        //获取时间对象
        ZonedDateTime time = Instant.now().atZone(ZoneId.of("Asia/Shanghai"));
        //解析/格式时间
        DateTimeFormatter dtf1 = DateTimeFormatter.ofPattern("yyyy/MM/dd HH:mm:ss EE a");
        //格式化
        System.out.println(dtf1.format(time));


        ZonedDateTime time2=Instant.now().atZone(ZoneId.of("Asia/Tokyo"));
        DateTimeFormatter dtf2=DateTimeFormatter.ofPattern("yyyy/MM/dd HH:mm:ss EE a");
        System.out.println(dtf2.format(time2));

    }
}

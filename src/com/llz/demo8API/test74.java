package com.llz.demo8API;

import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Date;

public class test74 {
    public static void main(String[] args) throws ParseException {
        //SimpleDateFormat类 规定时间的格式
        //指定模式，时间的形式      2023-11-11 13:27:06  yyyy-MM-dd HH-mm-ss yyyy年MM月dd日 HH:mm:ss
       // method();

        //定义一个字符串表示时间
        String str="2025-12-14 11:11:11";
        //利用空参构造创建对象
        SimpleDateFormat sdf=new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
        Date d=sdf.parse(str);
        System.out.println(d);

        //将一个格式的时间以另一种格式打印
        String str2="2000-11-11";
        //先获取一个格式的时间
        SimpleDateFormat sdf2=new SimpleDateFormat("yyyy-MM-dd");
        Date d2=sdf2.parse(str2);
        //再把第一个格式变成第二个格式
        SimpleDateFormat sdf3=new SimpleDateFormat("yyyy年MM月dd日");
        String str3=sdf3.format(d2);
        //打印
        System.out.println(str3);

    }

    private static void method() {
        //空参
        SimpleDateFormat sf1 = new SimpleDateFormat();
        Date d1 = new Date(0L);
        String str1 = sf1.format(d1);
        System.out.println(str1);  //默认格式：1970/1/1 08:00
        //带参构造
        SimpleDateFormat sf2 = new SimpleDateFormat("yyyy年MM月dd日 HH:mm:ss");
        String str2 = sf2.format(d1);
        System.out.println(str2);

        SimpleDateFormat sf3=new SimpleDateFormat("yyyy年MM月dd日 HH时mm分ss秒 EE");
        String str3 = sf3.format(d1);
        System.out.println(str3);
    }
}

package com.llz.demo5String;

import java.util.Scanner;

public class test41 {
    public static void main(String[] args) {
        //StringBuilder的内容可变
        //StringBuilder的构造方法
        StringBuilder sb0 = new StringBuilder();
        StringBuilder sb = new StringBuilder();
        //添加
        sb.append(1);
        sb.append(true);
        sb.append(23);
        //反转
        sb.reverse();
        //获取长度
        int len = sb.length();
        //toString
        String s = sb.toString();

        //打印
        //StringBuilder是java已经写好的类，在底层做了特殊处理，打印的不是地址值是属性值
        System.out.println(sb);

        //链式编程
        // int length= getString().substring(1).replace("a","b").length();
        //sb.append("aaa").append("bbb").append("ccc");
    }

    public static String getString() {
        Scanner sc = new Scanner(System.in);
        System.out.println("请输入一段字符串");
        String str = sc.next();
        return str;
    }
}

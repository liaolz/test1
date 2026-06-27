package com.llz.demo5String;

import java.util.Scanner;

public class test32 {
    public static void main(String[] args) {
        //字符串的内容不会改变，创建后不能改变
        //会创建一个新的字符串
       /* String s1 = "abc";
        s1="adf";*/

        //创建字符串的两种方法
        //new
       // String s2=new String();
       /* String s2="zxc";
        String s3="zxc";
        s3="lkj";
        System.out.println(s2);
        System.out.println(s3);*/

        //用字符串new出来的每一个字符地址不一样*******
       /* char[] c1={'a','b','c'};
        String s2=new String(c1);
        String s3=new String(c1);
        c1[1]='b';
        System.out.println(s2);
        System.out.println(s3);*/

        String s1=new String("abc");
        String s2="Abc";
        //引用数据类型比的是地址值，基本数据类型比的是数据值
        System.out.println(s1==s2);
        //比较字符串对象的内容是否相等
        boolean result=s1.equals(s2);
        System.out.println(result);
        //忽略大小写
        boolean result1=s1.equalsIgnoreCase(s2);
        System.out.println(result1);

        //
        Scanner sc=new Scanner(System.in);
        System.out.println("请输入一个字符串");
        String s3=sc.next();  //new出来的
        String s4="llz";
        System.out.println(s3==s4);

        //结论：以后只要是想比较字符串的内容，就必须要用String里面的方法
    }
}

package com.llz.demo8API;

import java.util.Scanner;

public class test81 {
    public static void main(String[] args) {
        //包装类:把基本数据类型变成引用数据类型
        //Integer有两种创建对象的方式
       /*
       new出来的
       Integer i1=new Integer(127);
        Integer i2=new Integer(127);
        System.out.println(i1==i2);//false

        Integer i3=new Integer(128);
        Integer i4=new Integer(128);
        System.out.println(i3==i4);//false

        intValue:拆箱，把Inteage类型变成int类型

        //静态方法
        当在-128~127（用的多）之间时，不会创建对象，在底层已经创建好了，会返回创建好的对象
        Integer i5=Integer.valueOf(127)
        Integer i6=Integer.valueOf(127)
        System.out.println(i5==i6);//true

        Integer i7=Integer.valueOf(128)
        Integer i8=Integer.valueOf(128)
        System.out.println(i7==i8);//false
        */
        //JDK5之后会自动装箱和自动拆箱
        //Integer可以看成和int是一样的
        Integer i = 10;
        //成员方法返回String：进制可能0开头，长度可能超过了范围
        //parseInt将字符串类型转化为int类型
        int j = i + 1;
        System.out.println(j);


        //不同的类型的数据不能直接计算，强类型语言
        int i1 = Integer.parseInt("123");
        System.out.println(i1 + 1);

        //在类型转换时，只能是数字，abc等会报错
        //8种基本数据类型除了Character都有对应的parseXxx方法
        String s1 = "true";
        boolean b = Boolean.parseBoolean(s1);
        System.out.println(b);


        //重写键盘录入方法
        Scanner sc = new Scanner(System.in);
        System.out.println("请输入一个整数");
//        int i2 = sc.nextInt();
//        System.out.println(i2);
//        String line = sc.nextLine();
//        System.out.println(line);
        //以后只用nextLine，想要那种类型再用对应的parseXxx就可以了
        String s = sc.nextLine();
        int i2 = Integer.parseInt(s);
        System.out.println(i2 + 1);


    }
}

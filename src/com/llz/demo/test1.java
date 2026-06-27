package com.llz.demo;

import java.util.Scanner;

public class test1 {
    public static void main(String[] args) {
        //System.out.printf补充
        //souf :分为两部分参数
        //第一部分参数；要输出的内容%s（%s就是占位）
        //第二部分内容；填充的内容
        System.out.printf("你好啊%s","zhangsan");
        System.out.println();
        System.out.printf("%s你好啊%s","zhangsan","lisi");
        System.out.println();


        //键盘录入：
        //第一套体系
        //nextInt():接收整数
        //nextDouble():接收小数
        //next():接受字符串
        //遇到空格，制表符，回车就停止接收。
        Scanner sc=new Scanner(System.in);
       /* System.out.println("请输入第一个数");
        int a=sc.nextInt();
        System.out.println(a);
        System.out.println("请输入第二个数");
        int b=sc.nextInt();
        System.out.println(b);*/
        //第二套体系：
        //nextLine():接受字符串
        //可以接收空格，制表符，遇到回车才结束
        System.out.println("请输入一个字符串");
        String s1=sc.nextLine();
        System.out.println(s1);
        System.out.println("请输入第二个字符串");
        String s2=sc.nextLine();
        System.out.println(s2);
        //两套体系不能混用：先用nextInt,再用nextLine会导致下面的nextLine接收不到数据


        //将字符串变成字符数组
        String str="adhg";
        char[] ch=str.toCharArray();

        //\t
        //在打印的时候，把前面的字符串长度补齐到8，或8的倍数

        //判断字符串第一个是否为指定的
        //返回值是boolean型
        String str3="axnand";
        boolean falg3=str3.startsWith("a");
        System.out.println(falg3);

        //代码块：局部代码块（提前结束变量）、构造代码块（抽取构造方法中重复的代码，写在成员变量的位置）、静态代码块static（自动触发、只执行一次）
        //静态代码块：随着类的加载而加载，不管创建几个对象都只执行一次，主要用于初始化数据，

        //适配器设计模式：当接口有多个方法，只要用其中几个就可以再定义一个（抽象）类来实现接口（xxxAdapter），空写所有方法，再来继承

        //局部变量、成员变量：成员变量类中方法外，可用private\satic\public等修饰有默认值 局部变量方法中，仅可用final修饰

        //private关键字：只能在本类中使用
        //this关键字：方法调用者的地址
        //static关键字：静态，可以修饰变量和方法，类名调用
        //super关键字：父类的成员变量
        //instanceof关键字：多态时转化成子类时判断
        //final关键字：修饰方法、类、变量，最终
        //权限修饰符：private<空着<protected(在其他包的子类可以用)<public
        //抽象类:abstract
        //interface:接口
        //implements:实现
    }
}

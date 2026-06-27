package com.llz.demo702;

public class test59 {
    public static void main(String[] args) {
        //包：管理不同的功能的java类
        //创建对象完整  com.llz.demo701.Animal a=new com.llz.demo701.Animal(); 全类名
        //太麻烦，因此导包 import com.llz.demo701.Animal; 使用同一个包时、使用java.lang包中的类时不要导包，使用两个包中的同类名时要使用全类名不能导包
        //final：修饰方法、类、变量 最终方法不能重写，最终内不能被继承，常量
        //修饰基本数据类型，数据值不能变化：修饰引用数据类型，地址值不能变化但对象内部可以变化。
        final int TEM_NUMBER=100;
        final String TEM_NUM="asdf";
        //TEM_NUM=  因为字符串内容不可变，所以一般赋值改变了地址
        final int[] TEM_ARR={1,2,3,4,5};
        TEM_ARR[0]=25;
        System.out.println(TEM_ARR[0]);
        //final int[] arr;
        //抽象类 abstract
        Frog f=new Frog("小哇",2);
        f.eat();
        f.drink();
        Dog d=new Dog("小勾",3);
        Sheep s=new Sheep("小洋",5);
        
    }
}
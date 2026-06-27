package com.llz.demo8API;

import com.google.gson.Gson;

public class test64 {
    public static void main(String[] args) throws CloneNotSupportedException {
        Object obj=new Object();
        String str=obj.toString(); //java.lang.Object@f6f4d33
        System.out.println(str);

        //System:类名 out:静态变量  System.out:获取打印的对象  println:方法，有toString
        System.out.println(str);  //java.lang.Object@f6f4d33

        String str1="abc";
        StringBuilder sb=new StringBuilder();
        System.out.println(str1.equals(sb.toString()));  //false  重写了equals方法，比较字符串内容
        System.out.println(sb.equals(str1));      //false 没有重写equals方法比较地址

        int[] data=new int[]{1,2,3,4,5,6,7,8,9};
        //浅克隆
        Person p1=new Person("zhangsan",20,data);
        //重写clone方法，，实现Cloneable接口，再调用
        Person p2=(Person)p1.clone();

        int[] arr=p2.getData();
        arr[0]=10;  //object中时浅克隆：把变量中的值完全拷贝
        System.out.println(p2.toString());
        //重写了toString方法，所以打印的是内容
        System.out.println(p1);


        //使用第三方工具，深克隆
        //1.导入到项目中
        //2.编写代码
        Gson gson=new Gson();
        //把对象变成字符串
        String s=gson.toJson(p1);
        //再把字符串变成对象
        Person p3 = gson.fromJson(s, Person.class);

    }
}

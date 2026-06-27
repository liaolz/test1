package com.llz.demo19;

public class test210 {
    public static void main(String[] args) {
        //注解：Annotation
        //也是对程序进行标注，注解是给编译器用的
        //Java已经存在的：@Override:重写方法  @Deprecated:表示方法已过时  @SuppressWarnings("all"):压制警告
        int a=10;

        //method();

        //自定义注解一般和反射在一起使用，单独存在没意义

        //元注解：注解上面的注解  @Target:决定自定义注解可以用在哪些地方    @Retention：：声明注解的生命周期
        //Target:TyPE:类、接口  Field:成员变量 METHOD:成员方法,在ElementType中
        //Retention:在RetentionPolicy,RUNTIME:所有阶段都存在

    }

    //已过时的方法可以继续使用，但有替代方案
    @Deprecated
    public static void method() {
        System.out.println("hello");
    }
}

package com.llz.demo19;

public class test209 {
    public static void main(String[] args) {
        //枚举类:是指将变量的值意义列出来，变量的值只限于列举出来的范围，如一周七天

        //自定义枚举类：无参构造，带参构造，抽象方法
        Light r=Light.GREEN;
        //System.out.println(r);

        Light2 r2=Light2.GREEN;
        //System.out.println(r2);
        //System.out.println(r2.getName());

        Light3 r3=Light3.GREEN;
        //System.out.println(r3);

        //自己定义麻烦，java提供了枚举类 enum
        Light0 r0=Light0.GREEN;
        System.out.println(r0);

        //定义枚举类要用enum
        //第一行必须是枚举项，分号可以省，但不推荐省
        //枚举可以有构造方法，但默认private
        //枚举在switch中使用
        //枚举可以有抽象方法，但要重写


    }
}

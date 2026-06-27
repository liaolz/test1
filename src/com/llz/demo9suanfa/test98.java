package com.llz.demo9suanfa;

import java.util.Arrays;
import java.util.Comparator;

public class test98 {
    public static void main(String[] args) {
        //Lambda表达式
        //格式：(参数列表)->{代码块}
        //函数式编程：强调做什么，而不是谁去做
        //面向对象：先找对象，让对象做事情

        //Lambda表达式简化匿名内部类的方式
        //只能简化函数式接口的匿名内部类
        //函数式接口：只有一个抽象方法的接口
        //@FunctionalInterface注解：用于检查接口是否是函数式接口

        Integer[] arr = {2, 3, 1, 5, 6, 7, 8, 4, 9,10};

        Arrays.sort(arr, new Comparator<Integer>() {
            @Override
            public int compare(Integer o1, Integer o2) {
                return o1 - o2;
            }
        });
        System.out.println(Arrays.toString(arr));

        Arrays.sort(arr, (Integer o1, Integer o2) -> {
            return o1 - o2;
        });
        System.out.println(Arrays.toString(arr));



        //Lambda表达式的省略规则
        //1.参数类型可以省略不写
        //2.如果只有一个参数，参数类型可以省略不写，同时()也可以省略不写
        //3.如果代码块只有一行，{}可以省略不写，分号也可以，return也可以省略不写，但要同时省略


    }
}

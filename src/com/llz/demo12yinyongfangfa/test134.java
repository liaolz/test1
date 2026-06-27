package com.llz.demo12yinyongfangfa;

import java.util.ArrayList;
import java.util.Collections;
import java.util.function.Function;

public class test134 {
    public static void main(String[] args) {
        //使用类名引用成员方法   类名：：成员方法
        //不能引用所有类中的方法，只能引用第一个参数类的方法
        //这种方法引用的规则：1.需要有函数式接口
        //2.被引用方法必须已经存在
        //3.被引用方法的形参，需要跟抽象方法的第二个形参到最后一个形参保持一致，返回值需要保持一致
        //4.被引用方法的功能需要满足当前的需求

        /*抽象方法的形参
            第一个形参：表示被引用方法的调用者，决定了可以引用哪些类中的方法
            在Stream流中，第一个参数一般都表示流里面的每一个数据
            假设流里面的数据是字符串，那么使用这种方式就只能引用String中的方法

            第二个参数到最后一个参数：跟被引用方法的形参保持一致，如果没有第二个形参了，被引用的方法必须是无参的成员方法
        */

        //集合里面的字符串大写输出
        //1.创建集合
        ArrayList<String> list = new ArrayList<>();
        //2.添加元素
        Collections.addAll(list,"aaa","bbb","ccc","ddd");
        //3.大写输出
        //拿着流里面的数据，去调用String类中的toUpperCase方法，方法的返回值就是nap转换之后的结果
        list.stream().map(String::toUpperCase)
                .forEach(System.out::println);

    }
}

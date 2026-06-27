package com.llz.demo11liu;

import java.util.ArrayList;
import java.util.Collections;
import java.util.function.Function;
import java.util.function.Predicate;

public class test126 {
    public static void main(String[] args) {
        //Stream流的中间方法
        //中间方法，返回新的Stream流，原来的Stream流只能使用一次，用链式编程
        //修改Stream流中的数据不会影响原来集合或数组中的数据

        ArrayList<String> list = new ArrayList<>();
        Collections.addAll(list,"张三","李四","王五","赵六","aaa","bbb","ccc","ddd","aaa","bbb");

        //filter  过滤
        /*list.stream().filter(( s)-> {
            //返回值为true,当前数据留下
            //返回值为false，舍弃
            return s.length() == 3;
        }).forEach(s->System.out.println(s));*/

        list.stream().filter(s->s.length()>2).forEach(s->System.out.println(s));

        //list.stream().limit(5).forEach(s->System.out.println(s));//获取前几个元素,与索引无关
        //list.stream().skip(2).forEach(s->System.out.println(s));

        //只打印部分元素
        list.stream().skip(2).limit(3).forEach(s->System.out.println(s));
        //可以先获取前面几个，在跳过前面几个
        //也可以先跳过前面几个，再获取前面几个1

        //底层是利用HashSet，依赖hashCode和equals方法，自定义的类需要重写,
        list.stream().distinct().forEach(s->System.out.println(s));

        //合并时尽可能保持类型一致,否则是父类 concat

        //转换流中的数据
        ArrayList<String> list1 = new ArrayList<>();
        Collections.addAll(list1,"张三-23","李四-24","王五-25","赵六-26");

        /*list1.stream().map(new Function<String, Integer>() {
            //第一个类型表示流中原有的数据的类型
            //第二个类型表示要转成的数据的类型
            //必须是引用数据类型

            //apply的形参：依次表示流中的每一个数据
            //返回值：表示转换之后的数据
            @Override
            public Integer apply(String s) {
                String[] arr = s.split("-");
                return Integer.parseInt(arr[1]);
            }
            //当map方法执行完毕后，流上的数据就变成了整数
            //所以forEach方法中的s就表示流里面的每一个数据，整数
        }).forEach(s->System.out.println(s));
*/
        list1.stream()
                .map(s->Integer.parseInt(s.split("-")[1]))
                .forEach(s->System.out.println(s));

    }
}

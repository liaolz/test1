package com.llz.demo12yinyongfangfa;

import java.util.ArrayList;
import java.util.Collections;
import java.util.function.Function;
import java.util.function.Predicate;

public class test132 {
    public static void main(String[] args) {
        //方法引用的分类
        //1.引用静态方法
        //2.引用成员方法：引用其他类的成员方法、 引用本类的成员方法、 引用父类的成员方法
        //3.引用构造方法
        //4.其他引用

        //引用静态方法：类：：方法名
        ArrayList<String> list = new ArrayList<>();
        Collections.addAll(list, "1","2","3","4","5");
        /*list.stream().map(new Function<String, Integer>() {
            @Override
            public Integer apply(String s) {
                return Integer.parseInt(s);
            }
        }).forEach(System.out::println);*/
        list.stream().map(Integer::parseInt).forEach(s->System.out.println(s));


        //引用成员方法： 对象：：成员方法
        //其他类：其他类对象：：方法名
        //本类：this：：方法名
        //父类：super：：方法名
        ArrayList<String> list2 = new ArrayList<>();
        Collections.addAll(list2,"张无忌","周芷若","赵敏","张强","张三丰");
        //list2.stream().filter(s->s.startsWith("张")).filter(s->s.length()==3).forEach(s->System.out.println(s));
        /*list2.stream().filter(new Predicate<String>() {
            @Override
            public boolean test(String s) {
                return s.startsWith("张")&&s.length()==3;
            }
        }).forEach(System.out::println);*/
        list2.stream().filter(new StringOperation()::StringJudge).forEach(s->System.out.println(s));
        //静态方法中是没有this的
        //list2.stream().filter(this::StringJudge).forEach(s-> System.out.println(s));
        list2.stream().filter(new test132()::StringJudge).forEach(s->System.out.println(s));


        //引用成员方法
        //本类：this：：方法名
        //父类：super：：方法名
        //两个的引用处不可以是静态方法
        //可以在类的构造方法里面使用



    }
    public boolean StringJudge(String s){
        return s.startsWith("张")&&s.length()==3;
    }
}

package com.llz.demo12yinyongfangfa;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.function.Function;
import java.util.stream.Collectors;

public class test133 {
    public static void main(String[] args) {
        //引用构造方法   类名：：new
        //为了创建对象

        //集合里面存储姓名和对象，要求将数据封装成Student对象，并存到集合中
        //1.创建集合
        ArrayList<String> list = new ArrayList<>();
        //2.添加数据
        Collections.addAll(list,"张无忌,15","周芷若,14","赵敏,13","张强,20","张三丰,100","张翠山,40","张良,35","王二麻子,37");
        //3.把数据封装成Student对象并收集
        List<Student> newlist = list.stream()
                .map(Student::new)
                .collect(Collectors.toList());

        System.out.println(newlist);


    }
}

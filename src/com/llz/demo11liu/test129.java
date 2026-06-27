package com.llz.demo11liu;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Map;
import java.util.stream.Collectors;

public class test129 {
    public static void main(String[] args) {
        //创建一个ArrayList集合添加"zhangsan,23"  "lisi,24"  "wangwu-25"
        //要求保留年龄大于等于24岁的，变更将其存到Map集合，姓名为键，年龄为值

        //1.先创建集合
        ArrayList<String> list = new ArrayList<>();
        //2.添加元素
        Collections.addAll(list,"zhangsan,23","lisi,24","wangwu,25");
        //3.过滤并保存
        Map<String, Integer> newMap = list.stream()
                .filter(s -> Integer.parseInt(s.split(",")[1]) >= 24)
                .collect(Collectors.toMap(s -> s.split(",")[0]
                        , s -> Integer.parseInt(s.split(",")[1])));
        System.out.println(newMap);

    }
}

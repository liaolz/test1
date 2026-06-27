package com.llz.demo12yinyongfangfa;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;

public class test136 {
    public static void main(String[] args) {
        //集合中存储一些字符串的数据，张三，23，收集到Student类型的数组中

        //1.先创建集合
        ArrayList<String> list = new ArrayList<>();
        //2.添加元素
        Collections.addAll(list,"张三,23","李四,24","王五,25","赵六,26");
        //3.收集到Student类型的数组中
        //先把String变成Students类型
        //再收集起来
        Student[] arr = list.stream().map(Student::new).toArray(Student[]::new);
        System.out.println(Arrays.toString(arr));

    }
}

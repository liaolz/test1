package com.llz.demo11liu;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import java.util.stream.Collectors;

public class test128 {
    public static void main(String[] args) {
        //数据过滤：定义一个集合，添加整数，过滤奇数，留下偶数，并将结果保存

        //1.先定义一个集合
        ArrayList<Integer> list = new ArrayList<>();
        //2.添加数据
        Collections.addAll(list,1,2,3,4,5,6,7,8,9,10);
        //3.过滤并保存
        //true就留下
        //Integer[] arr = list.stream().filter(n -> n % 2 == 0).toArray(value -> new Integer[value]);
        List<Integer> newList = list.stream().filter(n -> n % 2 == 0).collect(Collectors.toList());
        System.out.println(newList);

    }
}

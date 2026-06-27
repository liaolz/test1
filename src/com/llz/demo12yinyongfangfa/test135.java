package com.llz.demo12yinyongfangfa;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.function.IntFunction;

public class test135 {
    public static void main(String[] args) {
        //引用数组的构造方法  数据类型[]::new
        //数组的类型必须和流中的数据类型一致

        //集合中存储一些整数，收集到数组中
        //1.创建集合
        ArrayList<Integer> list = new ArrayList<>();
        //2.添加元素
        Collections.addAll(list,1,2,3,4,5,6,7,8);
        //3.收集到数组中
        /*Integer[] arr1 = list.stream().toArray(new IntFunction<Integer[]>() {
            @Override              其中泛型不可以写int等基本数据类型，泛型都是继承Object
            public Integer[] apply(int value) {
                return new Integer[value];
            }
        });*/
        Integer[] arr = list.stream().toArray(Integer[]::new);
        System.out.println(Arrays.toString(arr));

    }
}

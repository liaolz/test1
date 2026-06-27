package com.llz.demo9suanfa;

import java.util.Arrays;

public class test99 {
    public static void main(String[] args) {
        //定义一个字符串数组，按照字符串长度排序，短的在前面，长的在后面

        //Lambda表达式的省略规则
        //1.参数类型可以省略不写
        //2.如果只有一个参数，参数类型可以省略不写，同时()也可以省略不写
        //3.如果代码块只有一行，{}可以省略不写，分号也可以，return也可以省略不写，但要同时省略

        String[] arr = {"a","aaaa","aaa","aa"};
        Arrays.sort(arr, ( o1,  o2)-> o1.length() - o2.length());
        System.out.println(Arrays.toString(arr));//[a, aa, aaa, aaaa]
    }
}

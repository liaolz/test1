package com.llz.demo10jihe2;

import java.util.Map;
import java.util.Set;
import java.util.TreeMap;

public class test117 {
    public static void main(String[] args) {
        //需求：定义一段字符，统计字符出现的次数，并输出a(5)b(4)c(3)d(2)e(1)
        //利用map集合来进行统计
        //题目中没有要求对结果进行排序，则用HashMap
        //对结果要求排序，则用TreeMap

        //1.先定义一段字符串
        String str="aababcabcdabcde";

        //2.定义集合，统计次数
        TreeMap<Character,Integer> map=new TreeMap<>();

        //3.遍历字符串，得到每一个字符
        for (int i = 0; i < str.length(); i++) {
            char c = str.charAt(i);
            if (map.containsKey(c)) {
                map.put(c, map.get(c) + 1);
            }else{
                map.put(c,1);
            }
        }

        //4.遍历集合并打印
        Set<Map.Entry<Character, Integer>> entries = map.entrySet();
        for (Map.Entry<Character, Integer> entry : entries) {
            System.out.print(entry.getKey()+"("+entry.getValue()+") ");
        }

        StringBuilder sb=new StringBuilder();
        map.forEach((k,v)-> sb.append(k).append("(").append(v).append(") "));

    }
}

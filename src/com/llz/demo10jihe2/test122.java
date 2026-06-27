package com.llz.demo10jihe2;

import java.util.*;

public class test122 {
    public static void main(String[] args) {
        //定义一个Map集合，键表示省份，值表示市，但是市有多个，并打印

        //1.定义集合，用来存储市,双列集合
        Map<String, ArrayList<String>> map = new HashMap<>();
        ArrayList<String> city1 = new ArrayList<>();
        ArrayList<String> city2 = new ArrayList<>();
        ArrayList<String> city3 = new ArrayList<>();

        //2.添加元素
        Collections.addAll(city1, "南京市", "苏州市", "扬州市", "无锡市", "常州市");
        Collections.addAll(city2, "武汉市", "孝感市", "十堰市", "宜昌市", "鄂州市");
        Collections.addAll(city3, "石家庄市", "唐山市", "邢台市", "保定市", "张家口市");
        map.put("江苏省", city1);
        map.put("湖北省", city2);
        map.put("河北省", city3);

        //3.打印
        map.forEach((key, strings) -> {
            StringJoiner sj = new StringJoiner(",", "", "");
            for (String city : strings) {
                sj.add(city);
            }
            System.out.println(key + " = " + sj);
        });


    }
}

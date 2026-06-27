package com.llz.demo11liu;

import java.util.*;
import java.util.stream.Stream;

public class test125 {
    public static void main(String[] args) {
        //Stream流：结合Lambda表达式，简化数组，集合的操作
        //1.先得到一条Steam流，把数据放到上面
        //2.利用Steam中的API操作
        //中间方法、终结方法

        //获得流的方法
        //1.单列集合
        ArrayList<String> list = new ArrayList<>();
        Collections.addAll(list,"a","b","c","d","e","f","g","h");
        Stream<String> steam1 = list.stream();
        //打印  也可以使用链式编程
        //steam1.forEach(s-> System.out.println(s));

        //2.双列集合
        //无法直接使用，需要转换成单列集合
        HashMap<String,Integer> hm = new HashMap<>();
        hm.put("a",1);
        hm.put("b",2);
        hm.put("c",3);
        hm.put("d",4);
        hm.put("e",5);
        //1
        Set<Map.Entry<String, Integer>> entries = hm.entrySet();
        //entries.stream().forEach(s-> System.out.println(s));
        //2
        Set<String> keys = hm.keySet();
        keys.stream().forEach(s-> System.out.println(s+":"+hm.get(s)));

        //3.数组:利用Arrays工具类中的方法
        String[] str={"a","b","c","d","e","f","g","h"};
        int[] arr={1,2,3,4,5,6,7,8,9};
        //Arrays.stream(str).forEach(s-> System.out.println(s));

        //4.离散的数据，但必须是同种类型的
        //Stream.of(1,3,5,7,9,11,13).forEach(s-> System.out.println(s));
        //Stream.of('a','b','c','d','e','f','g','h').forEach(s-> System.out.println(s));

        //注意
        //Stream接口中of方法：
        //方法的形参是可变参数，可以传递一推零散的数据，也可以传递数组
        //但是数组必须是引用数据类型，如果传递基本数据类型，就会把整个数组当作一个元素放到Stream流中
        Stream.of(arr).forEach(s-> System.out.println(s));//[I@5674cd4d
        Stream.of(str).forEach(s-> System.out.println(s));

    }
}

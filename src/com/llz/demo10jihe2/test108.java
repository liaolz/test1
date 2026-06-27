package com.llz.demo10jihe2;

import java.util.HashSet;
import java.util.Set;

public class test108 {
    public static void main(String[] args) {
        //set系列集合   无序 不可重复 无索引
        //HashSet LinkedHashSet TreeSet

        Set<String> s = new HashSet<>();

        //不可重复
        s.add("aaa");
        boolean flag2 = s.add("aaa");
        s.add("bbb");
        s.add("ccc");

        //无序
        // System.out.println(s);//[aaa, ccc, bbb]

        //遍历
        // Iterator<String> it = s.iterator();
        //while(it.hasNext()){
        //  System.out.println(it.next());
        // }
        //  for (String str : s) {
        //   System.out.println(str);
        //  }
        s.forEach(str -> System.out.println(str));

    }
}

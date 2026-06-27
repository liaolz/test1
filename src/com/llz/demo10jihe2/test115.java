package com.llz.demo10jihe2;

import java.util.LinkedHashMap;

public class test115 {
    public static void main(String[] args) {
        //LinkedHashMap
        //由键决定，有序， 不重复， 无索引
        //底层：依然是哈希表，只是每一个键值对对象又额外多了一个双链表机制记录存储的顺序

        LinkedHashMap<String, Integer> lhm = new LinkedHashMap<>();

        lhm.put("a", 123);
        lhm.put("a", 111);
        lhm.put("d", 456);
        lhm.put("c", 789);

        System.out.println(lhm);//{a=111, d=456, c=789}

    }
}

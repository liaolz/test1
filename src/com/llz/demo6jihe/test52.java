package com.llz.demo6jihe;

import java.util.ArrayList;

public class test52 {
    public static void main(String[] args) {
        ArrayList<String> list = new ArrayList<>();
        list.add("aaa");
        list.add("bbb");
        list.add("ccc");
        list.add("ddd");
        System.out.println(list);
        System.out.print("[");
        for (int i = 0; i < list.size(); i++) {
            String s = list.get(i);
            if (i == list.size() - 1) {
                System.out.print(s);
            } else {
                System.out.print(s + ", ");
            }
        }
        System.out.println("]");


        //包装类
        /*byte-->Byte
        short-->Short
        char-->Character         int-->Integer
       long-->Long float-->Float  double-->Double  boolean-->Boolean
        */
        ArrayList<Integer> list1 = new ArrayList<>();
        //int和Integer可以互相转化
        list1.add(1);
        list1.add(2);
        list1.add(3);
        System.out.println(list1);
    }
}

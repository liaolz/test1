package com.llz.demo5String;

import java.util.StringJoiner;

public class test43 {
    public static void main(String[] args) {
        //StringJoiner
        //更加方便于拼接字符
        int[] arr={1,2,3,4,5};
        //构造方法
       /* StringJoiner sj1=new StringJoiner(",");//间隔符号
        StringJoiner sj=new StringJoiner(",","[","]");//间隔符号、开始符号、结束符号
        for(int i=0;i<arr.length;i++){
            sj.add(arr[i]+"");
        }*/
        StringJoiner sj=new StringJoiner("-");
        //1.添加元素
        sj.add("aaa").add("bbb").add("ccc");
        System.out.println(sj);
        //2.len
        int length=sj.length();
        //3.toString
        String str=sj.toString();
    }
}

package com.llz.demo5String;

public class test44 {
    public static void main(String[] args) {
        String s1="a";
        String s2=s1+"b";      //实际上是new StringBuilder().append("b").toString();
        //StringBuilder 源码
        StringBuilder sb=new StringBuilder();
        //默认创建一个长度为16的字节数组
        //大于16就扩容2*原来的容量+2
        //扩容之后还不够就以实际的为准
        System.out.println(sb.capacity());//16  容量：最多存多少
        System.out.println(sb.length());//0  长度：已经存了
        sb.append("abcdefghijklmnopqrstuvwxyz0123456789");
        System.out.println(sb.capacity());//36
        System.out.println(sb.length());//36
    }
}

package com.llz.demo5String;

import java.util.Scanner;

public class test37 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("请输入一段字符串");
        String s = sc.next();
        String result = reverser(s);
        System.out.println(result);
    }

    //定义方法反转字符串
    public static String reverser(String s) {
        int length = s.length();
        String result = "";
        for (int i = length - 1; i >= 0; i--) {
            //i 表示字符串中每一个索引(倒着来得)
            char c = s.charAt(i);
            result += c;
        }
        return result;
    }
}

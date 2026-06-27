package com.llz.demo5String;

import java.util.Scanner;

public class test34 {
    public static void main(String[] args) {
        //键盘录入一个字符串
        Scanner sc = new Scanner(System.in);
        System.out.println("请输入一个字符串");
        String str = sc.next();
        //遍历字符串****
        int len = str.length();
        for (int i = 0; i < len; i++) {
            char c = str.charAt(i);
            System.out.print(c + "  ");
        }
    }
}

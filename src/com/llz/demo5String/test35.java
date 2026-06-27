package com.llz.demo5String;

import java.util.Scanner;

public class test35 {
    public static void main(String[] args) {
        //统计字符串中大写、小写、数字出现的次数
        Scanner sc = new Scanner(System.in);
        System.out.println("请输入一段字符串");
        String str = sc.next();
        //统计
        int length = str.length();
        int bigCount = 0;
        int smallCount = 0;
        int numCount = 0;
        for (int i = 0; i < length; i++) {
            char c = str.charAt(i);
            if (c >= 'a' && c <= 'z') {
                smallCount++;
            } else if (c >= 'A' && c <= 'Z') {
                bigCount++;
            } else if (c >= '0' && c <= '9') {
                numCount++;
            }
        }
        System.out.println("大写字母的个数是：" + bigCount + "个");
        System.out.println("小写字母的个数是：" + smallCount + "个");
        System.out.println("数字的个数是：" + numCount + "个");
    }
}

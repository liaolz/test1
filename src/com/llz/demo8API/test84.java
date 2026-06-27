package com.llz.demo8API;

import java.util.Scanner;

public class test84 {
    public static void main(String[] args) {
        //定义一个方法实现将一个十进制的数字变成字符串表示的二进制
        Scanner sc = new Scanner(System.in);
        System.out.println("请输入一个整数");
        String str = sc.nextLine();
        int num = Integer.parseInt(str);
        System.out.println(toBinaryString(num));
        //验证
        System.out.println(Integer.toBinaryString(num));
    }


    public static String toBinaryString(int num) {
        //定义一个StringBuilder用来拼接余数
        StringBuilder sb = new StringBuilder();
        //利用循环不断除以2获取余数
        while (true) {
            int remaindar = num % 2;
            num = num / 2;
            sb.append(remaindar);
            //也可以用insert方法插入到第一位,倒着插
            if (num == 0) {
                break;
            }
        }
        return sb.reverse().toString();
    }

}

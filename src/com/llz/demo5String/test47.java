package com.llz.demo5String;

import java.util.Random;
import java.util.Scanner;

public class test47 {
    public static void main(String[] args) {
        //键盘输入任意字符串，打乱里面的内容
        //键盘录入
        Scanner sc = new Scanner(System.in);
        System.out.println("请输入一段字符串");
        String str=sc.next();

        //打乱字符串
        String resultStr=upsetString(str);
        System.out.println(resultStr);

    }
    //打乱字符串
    public static String upsetString(String s){
        Random r = new Random();
        char[] chars = s.toCharArray();
        for (int i = 0; i < chars.length; i++) {
            int rand = r.nextInt(chars.length);
            //注意是交换，要定义一个临时变量存贮
            char temp = chars[i];
            chars[i] = chars[rand];
            chars[rand] = temp;
        }
        return new String(chars);
    }
}

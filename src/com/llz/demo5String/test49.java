package com.llz.demo5String;

public class test49 {
    public static void main(String[] args) {
        //给定两个以字符串形式的整数，返回两个整数的乘积，以字符串形式输出
        String num1="123456";
        String num2="123";

        //要将两个字符串变成两个整数相乘
        //先将字符串变成字符数组，再将字符数组变成数字*********
        char[] ch1=num1.toCharArray();
        char[] ch2=num2.toCharArray();
        int n1=0,n2=0;
        for (int i = 0; i < ch1.length; i++) {
            int num=(int)ch1[i]-48;
            n1=n1*10+num;
        }
        for (int i = 0; i < ch2.length; i++) {
            int num=(int)ch1[i]-48;
            n2=n2*10+num;
        }
        String result=n1*n2+"";
        System.out.println(result);
    }
}

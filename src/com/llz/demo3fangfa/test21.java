package com.llz.demo3fangfa;

import java.util.Scanner;

public class test21 {
    public static void main(String[] arg
    ) {
        //密码加密：先把每一位加上5，再每一位取10的模，再反转数列

        //将密码存到数组中******************************************
        Scanner sc = new Scanner(System.in);
        System.out.println("请输入初始密码");
        int number = sc.nextInt();
        //定义一个临时变量用来存储数字，用于存到数组中
        int tempnumber = number;
        int count = 0;
        //先得到数组的长度
        while (number != 0) {
            number = number / 10;
            count++;
        }
        //将数字存储到数组中
        int[] arr = new int[count];
        for (int i = 0; i < arr.length; i++) {
            arr[arr.length - i - 1] = tempnumber % 10;
            tempnumber /= 10;
        }
        //密码加密操作
        for (int i = 0; i < arr.length; i++) {
            arr[i] = arr[i] + 5;
        }
        for (int i = 0; i < arr.length; i++) {
            arr[i] = arr[i] % 10;
        }
        for (int i = 0, j = arr.length - 1; i < j; i++, j--) {
            int tem = arr[i];
            arr[i] = arr[j];
            arr[j] = tem;
        }
        //将数组输出成数字
        int finalnumber = 0;
        for (int i = 0; i < arr.length; i++) {
            //将数组拼接成一个整数****
            finalnumber = finalnumber * 10 + arr[i];
        }

        System.out.println("加密后的的密码是" + finalnumber);
    }
}

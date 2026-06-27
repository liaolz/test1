package com.llz.demo1xunhuan;

import java.util.Scanner;

public class test02 {
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        //判断是不是回文数
        System.out.println("请输入一个数字");
        int number=sc.nextInt();
        int temper=number;
        int result=0;
        while(number!=0){
            int x=number%10;
            number=number/10;
            result=result*10+x;
        }
        System.out.println(temper==result);
    }
}

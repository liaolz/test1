package com.llz.demo1xunhuan;

import java.util.Scanner;

public class test04 {
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        System.out.println("请输入被除数");
        //除法
        int dividend=sc.nextInt();
        System.out.println("请输入除数");
        int divisor=sc.nextInt();
        int shan=0;
        while(dividend>=divisor){
            dividend=dividend-divisor;
            shan++;
        }
        System.out.println("商是"+ shan);
        System.out.println("余是"+ dividend);
    }
}

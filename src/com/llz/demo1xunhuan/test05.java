package com.llz.demo1xunhuan;

public class test05 {
    public static void main(String[] args){
        //判断数字
        for (int i = 1; i <= 100; i++) {
            if(i%7==0||i%10==7||i/10%10==7){
                System.out.println(" ");
                continue;
            }
            System.out.println(i);
        }
    }
}

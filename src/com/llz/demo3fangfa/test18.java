package com.llz.demo3fangfa;

public class test18 {
    public static void main(String[] args) {
        //判断素数
        int account = 0;
        for (int i = 101; i <= 200; i++) {
            boolean flag = true;
            for (int j = 2; j < i; j++) {
                //内循环：判断是否为质数
                if (i % j == 0) {
                    flag = false;
                    //这里的break跳出的是单层循环，内循环
                    break;
                }
            }
            if (flag) {
                System.out.println("当前数字" + i + "是质数");
                account++;
            }
        }
        System.out.println("一共有" + account + "个质数");
    }
}

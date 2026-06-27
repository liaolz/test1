package com.llz.demo2shuzu;

import java.util.Random;
import java.util.Scanner;

public class test08 {
    //随机数的生成；
    public static void main(String[] args) {
        Random r = new Random();
        int number = r.nextInt(100) + 1;
        Scanner sc = new Scanner(System.in);
        //保底机制
        int counter = 0;
        while (true) {
            System.out.println("请输入你要猜的数字");
            int guessNumber = sc.nextInt();
            counter++;
            //计数器原理
            if (counter == 360) {
                break;
            }
            if (number == guessNumber) {
                System.out.println("猜对了");
                break;
            } else {
                if (number > guessNumber) {
                    System.out.println("猜小了");
                } else {
                    System.out.println("猜大了");
                }
            }
        }
    }
}


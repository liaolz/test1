package com.llz.demo3fangfa;

import java.util.Random;
import java.util.Scanner;

public class test24 {
    public static void main(String[] args) {
        //双色球中奖
        /* 核心思想：先生成中奖的号码，利用随机数，其中进行范围的限定，篮球和红球分开存入，并且需要判断是否已经存入，所以需要再定义一个判断是否存在的方法
        其次是用户号码的输入，同样需要范围的限定，红球和篮球分开存，并且判断是否已经存入
        在进行计数；红球中了几个其中不分先后顺序，篮球中了几个
        最后进行判断等次
         */




        //生成中奖号码
        int[] arr = creatNumber();

        //将中奖的号码打印出来
        System.out.println("*******");
        for (int i = 0; i < arr.length; i++) {
            System.out.print(arr[i] + "  ");
        }
        System.out.println("*******");
        //用户输入彩票号码
        int[] userNumber = userInputNumber();

        //判断用户中奖情况
        //红球中奖号码  蓝球中奖号码数量
        int redCount = 0;
        int blueCount = 0;
        for (int i = 0; i < userNumber.length - 1; i++) {
            int redNumber = userNumber[i];
            //内循环判断用户的某一个号码是否为中奖号码
            for (int j = 0; j < arr.length - 1; j++) {
                if (redNumber == arr[j]) {
                    redCount++;
                    //找到了就跳出循环，继续判断下一个号码
                    break;
                }
            }
        }

        int blueNumber = userNumber[userNumber.length - 1];
        if (blueNumber == arr[arr.length - 1]) {
            blueCount++;
        }
        if (redCount == 6 && blueCount == 1) {
            System.out.println("恭喜你，中了1000万");
        } else if (redCount == 6 && blueCount == 0) {
            System.out.println("恭喜你，中了500万");
        } else if (redCount == 5 && blueCount == 1) {
            System.out.println("恭喜你，中了3000");
        } else if ((redCount == 5 && blueCount == 0) || (redCount == 4 && blueCount == 1)) {
            System.out.println("恭喜你，中了200");
        } else if ((redCount == 4 && blueCount == 0) || (redCount == 3 && blueCount == 1)) {
            System.out.println("恭喜你，中了10");
        } else if ((redCount == 2 && blueCount == 1) || (redCount == 1 && blueCount == 1) || (redCount == 0 && blueCount == 1)) {
            System.out.println("恭喜你，中了5");
        } else {
            System.out.println("谢谢参与，未中奖");
        }

    }

    //用户的号码
    public static int[] userInputNumber() {
        int[] arr = new int[7];
        Scanner sc = new Scanner(System.in);
        for (int i = 0; i < 6; ) {
            System.out.println("请输入第" + (i + 1) + "个红球号码");
            int redNumber = sc.nextInt();
            if (redNumber >= 1 && redNumber <= 33) {
                boolean flag = contains(arr, redNumber);
                if (!flag) {
                    arr[i] = redNumber;
                    i++;
                } else {
                    System.out.println("当前红球号码已存在");
                }
            } else {
                System.out.println("当前红球超出范围");
            }
        }
        System.out.println("请输入蓝球号码");
        //快捷键 ctrl+alt+t将一些的代码变成循环或者判断等
        while (true) {
            int blueNumber = sc.nextInt();
            if (blueNumber >= 1 && blueNumber <= 16) {
                arr[arr.length - 1] = blueNumber;
                break;
            } else {
                System.out.println("当前蓝球号码超出范围");
            }
        }
        return arr;
    }

    //模拟中奖号码
    public static int[] creatNumber() {
        Random r = new Random();
        int[] arr = new int[7];
        for (int i = 0; i < 6; ) {
            //获取红球号码
            int redNumber = r.nextInt(33) + 1;
            boolean flag = contains(arr, redNumber);
            if (!flag) {
                arr[i] = redNumber;
                i++;
            }
        }
        //获取蓝球号码
        int blueNumber = r.nextInt(16) + 1;
        arr[arr.length - 1] = blueNumber;
        return arr;
    }

    //判断是否已经有这个号码
    public static boolean contains(int[] arr, int target) {
        for (int i = 0; i < arr.length; i++) {
            if (arr[i] == target) {
                return true;
            }
        }
        return false;
    }
}

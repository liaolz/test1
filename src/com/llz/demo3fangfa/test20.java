package com.llz.demo3fangfa;

import java.util.Scanner;

public class test20 {
    public static void main(String[] args) {
        //评委打分系统
        Scanner sc = new Scanner(System.in);
        int[] scores = new int[6];
        for (int i = 0; i < 6; ) {
            System.out.println("请输入要打的分数");
            int score = sc.nextInt();
            if (score >= 0 && score <= 100) {
                scores[i] = score;
                i++;
            } else {
                System.out.println("录入数据错误，请重新输入");
            }
        }
        int maxScore = max(scores);
        int minScore = min(scores);
        int sum = 0;
        int avg = 0;
        for (int i = 0; i < scores.length; i++) {
            sum += scores[i];
        }
        avg = (sum - maxScore - minScore) / (scores.length - 2);
        System.out.println("选手得分为" + avg);
    }

    //求最大值
    public static int max(int[] arr) {
        int max = arr[0];
        for (int i = 1; i < arr.length; i++) {
            if (max < arr[i]) {
                max = arr[i];
            }
        }
        return max;
    }

    //求最小值
    //快捷键：批量修改  ctrl+r***
    public static int min(int[] arr) {
        int min = arr[0];
        for (int i = 1; i < arr.length; i++) {
            if (min > arr[i]) {
                min = arr[i];
            }
        }
        return min;
    }
}

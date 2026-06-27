package com.llz.demo2shuzu;

import java.util.Random;

public class test11 {
    public static void main(String[] args) {
        //求最值
        int[] arr = {33, 5, 22, 44, 55};
        int max = arr[0];//一定要是数组中的元素
        for (int i = 1; i < arr.length; i++) {    //初始可以不是0，自己跟自己比，可以提高效率
            if (arr[i] > max) {
                max = arr[i];
            }
        }
        System.out.println("最大数是" + max);

        //遍历数组求和
        Random r = new Random();
        int[] arr1 = new int[10];
        int sum = 0;
        //赋值
        for (int i = 0; i < arr1.length; i++) {
            arr1[i] = r.nextInt(100) + 1;
        }
        //求和
        for (int i = 0; i < arr1.length; i++) {
            sum += arr1[i];
        }
        System.out.println("生成的随机数求和是" + sum);
        //求平均数
        int avg = sum / arr1.length;
        System.out.println("生成的随机数的平均值是" + avg);
        //求数组中有多少数比平均数小
        int count = 0;
        for (int i = 0; i < arr1.length; i++) {
            if (arr1[i] < avg) {
                count++;
            }
        }
        System.out.println("在数组中有" + count + "个比平均数小");

        //遍历数组，验证答案
        for (int i = 0; i < arr1.length; i++) {
            System.out.print(arr1[i] + "  ");
        }
    }
}

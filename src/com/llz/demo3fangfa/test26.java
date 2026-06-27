package com.llz.demo3fangfa;

public class test26 {
    public static void main(String[] args) {
        //二维数组练习
        int[][] yearArrArr = {
                {22, 66, 44},
                {77, 33, 88},
                {25, 45, 65},
                {11, 66, 99}
        };

        int yearSum = 0;
        //遍历二维数组
        for (int i = 0; i < yearArrArr.length; i++) {
            yearSum = yearSum + getSum(yearArrArr[i]);
        }
        System.out.println("总和是" + yearSum + "万元");
    }

    //定义一个方法计算每一个季度的营业额
    public static int getSum(int[] arr) {
        int sum = 0;
        for (int i = 0; i < arr.length; i++) {
            sum += arr[i];
        }
        return sum;
    }
}

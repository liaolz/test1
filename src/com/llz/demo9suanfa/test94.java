package com.llz.demo9suanfa;

import java.util.Random;

public class test94 {
    public static void main(String[] args) {
        //快速排序
        //确定每一个数字的位置
        //第一轮：以0索引的数字为基准数，确定基准数在数组中正确的位置，比基准数小的全部在左边，比基准数大的在右边
        //用两个变量来存储开头索引和结束索引，不包含0索引，start和end，
        // end先来遍历，当遇到比0索引小的就停下，start再来遍历，遇到比0索引大的就停下，然后交换和end索引的值，直到end和start
        //指向同一个值
       // int[] arr = {6, 1, 2, 7, 9, 3, 4, 5, 10, 8};

        int[] arr=new int[1000000];

        Random r=new Random();
        for(int i=0;i<arr.length;i++){
            arr[i]=r.nextInt();
        }

        long start=System.currentTimeMillis();
        quickSort(arr, 0, arr.length - 1);
        long end=System.currentTimeMillis();
        System.out.println(end-start);

        //printArray(arr);
    }


    //参数一：要排序的数组   参数二：要排序的数组的起始索引，参数三：要排序数组的结束索引
    public static void quickSort(int[] arr, int i, int j) {
        //定义两个变量记录要查找的范围
        int start = i;
        int end = j;

        //递归的出口
        if (start > end) {
            return;
        }


        //记录基准数
        int baseNumber = arr[i];

        //利用循环找到要交换的数字
        while (start != end) {
            //利用end，从后往前找，找到比基准数小的
            while (true) {
                if (end <= start || arr[end] < baseNumber) {
                    break;
                }
                end--;
            }
            //利用start，从前往后找，找到比基准数大的
            while (true) {
                if (end <= start || arr[start] > baseNumber) {
                    break;
                }
                start++;
            }
            //把end和start指向的值交换
            int temp = arr[start];
            arr[start] = arr[end];
            arr[end] = temp;
        }
        //当start和end指向同一个值就结束，找到了基准数应存入的位置，基准数归位
        int temp = arr[i];
        arr[i] = arr[end];
        arr[end] = temp;


        //确定6左边的范围，用递归
        //start记录的是6的索引
        quickSort(arr, i, start - 1);
        //确定6右边的范围，重复
        quickSort(arr, start + 1, j);

    }


    public static void printArray(int[] arr) {
        for (int i = 0; i < arr.length; i++) {
            System.out.print(arr[i] + " ");
        }
        System.out.println();
    }
}

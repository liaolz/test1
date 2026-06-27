package com.llz.demo9suanfa;

public class test90 {
    public static void main(String[] args) {
        //排序算法:冒泡排序，  选择排序、  插入排序、  快速排序
        //希尔排序、  归并排序、 堆排序、 计数排序、  桶排序、  基数排序

        //冒泡排序
        //相邻的数据两两比较，小的放前面，大的放后面（从小到大）
        //第一轮循环结束，最大值已经找到，第二轮继续在剩余的比较，少循环一次，  n个数据循环n-1次

        int[] arr = {2, 4, 5, 3, 1};
        //排序

        //一共要执行多少次
        for (int i = 0; i < arr.length - 1; i++) {
            //第i轮
            for (int j = 0; j < arr.length - 1 - i; j++) {
                //i依次表示数组中每一个索引：0，1，2，3，4
                //因此，是长度减一
                if (arr[j] > arr[j + 1]) {
                    int temp = arr[j];
                    arr[j] = arr[j + 1];
                    arr[j + 1] = temp;
                }
            }
        }

        //第一轮


        printArr(arr);
    }

    private static void printArr(int[] arr) {
        //遍历数组
        for (int i = 0; i < arr.length; i++) {
            System.out.print(arr[i] + " ");
        }
        System.out.println();
    }
}

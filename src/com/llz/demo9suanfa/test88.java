package com.llz.demo9suanfa;

public class test88 {
    public static void main(String[] args) {
        //二分查找或者折半查找
        //数组中的数据必须是有序的 从小到大  从大到小
        //每次排除一半的查找范围（二分法）

        int[] arr = {7, 23, 79, 81, 103, 127, 131, 147};
        //返回索引
        System.out.println(binarySearch(arr, 81));


        //插值查找:s=数据分布先对比较均匀{1，2，3，4，5，6，7，8，9}
        //  int mid=min+(num-arr[min])/(arr[max]-arr[min])*(max-min);       0+（3-0）/（9-1）*（8-0）
        //3-0除以9-1就是要查找的数字在数组中的比例，再乘以长度


        //斐波那契查找：
        //mid=min+黄金分割点左半边长度-1

    }

    public static int binarySearch(int[] arr, int number) {
        //定义两个变量，记录要查找的数组的范围
        int min = 0;
        int max = arr.length - 1;
        //利用循环不断地去查找要查询的数据
        while (true) {
            if (min > max) {
                return -1;
            }
            //找数据，找到min和max的中间位置
            int mid = (max - min) / 2;
            //用mid指向的元素与要查找的数字比较
            if (arr[mid] > number) {
                //number在mid的左边
                max = mid - 1;
            } else if (arr[mid] < number) {
                //number在mid的右边
                min = mid + 1;
            } else if (arr[mid] == number) {
                //number与mid相同
                return mid;
            }
        }

    }
}

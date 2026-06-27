package com.llz.demo9suanfa;

import java.util.ArrayList;

public class test87 {
    public static void main(String[] args) {
        //算法
        //1.查找算法：基本查找、  二分查找、  分块查找、
        //插值查找、斐波那契查找、树表查找、哈希查找

        //基本查找：把数据放到一个容器中，再挨个查找
        int[] arr = {131, 127, 147, 81, 103, 23, 7, 81};
        int num = 81;
        //查找数组中是否存在某个数
        System.out.println(basicSearch(arr, num));
        //查找数组中是否存在某个数，并且返回索引，不考虑是否重复
        System.out.println(basicSearch2(arr, num));
        //查找数组中是否存在某个数，并且返回索引，考虑重复
        ArrayList<Integer> list = basicSearch3(arr, num);
        System.out.println(list);


    }

    //需要数组参数  要查找的元素
    public static boolean basicSearch(int[] arr, int target) {
        for (int i = 0; i < arr.length; i++) {
            if (arr[i] == target) {
                return true;
            }
        }
        return false;
    }

    public static int basicSearch2(int[] arr, int target) {
        int index = 0;
        for (int i = 0; i < arr.length; i++) {
            if (arr[i] == target) {
                index = i;
                return index;
            }
        }
        return -1;
    }

    public static ArrayList<Integer> basicSearch3(int[] arr, int target) {
        ArrayList<Integer> result = new ArrayList<>();
        for (int i = 0; i < arr.length; i++) {
            if (arr[i] == target) {
                result.add(i);
            }
        }
        return result;
    }
}

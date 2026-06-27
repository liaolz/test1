package com.llz.demo2shuzu;

public class test12 {
    public static void main(String[] args) {
        //交换数组的元素
        int[] arr1 = {1, 2, 3, 4, 5};
        int[] arr2 = new int[5];
        for (int i = 0; i < arr1.length; i++) {
            arr2[arr1.length - i - 1] = arr1[i];
        }
        for (int i = 0; i < arr2.length; i++) {
            System.out.println(arr2[i]);
        }
        //定义一个临时变量，用来存储原来的数据
        int[] arr3 = {1, 2, 3, 4, 5};
        int temp = arr3[0];
        arr3[0] = arr3[4];
        arr3[4] = temp;
        for (int i = 0; i < arr3.length; i++) {
            System.out.print(arr3[i] + "  ");
        }
        System.out.println();
        //交换数组的元素
        int[] arr4 = {1, 2, 3, 4, 5};
        //用循环交换
        for (int i = 0, j = arr4.length-1; i < j; i++, j--) {
            int temper = arr4[i];
            arr4[i] = arr4[j];
            arr4[j] = temper;
        }
        for (int i = 0; i < arr4.length; i++) {
            System.out.print(arr4[i] + "  ");
        }
    }
}
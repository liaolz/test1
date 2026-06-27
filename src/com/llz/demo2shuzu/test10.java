package com.llz.demo2shuzu;

public class test10 {
    public static void main(String[] args) {
        int[] arr1 = {1, 2, 3, 4, 5, 6, 7, 8, 9};
        int count = 0;
        for (int i = 0; i < arr1.length; i++) {
            if (arr1[i] % 3 == 0) {
                count++;
            }
        }
        System.out.println("数组中能被3整除的有" + count + "个");

        int[] arr2 = {1, 2, 3, 4, 5, 6, 7, 8, 9, 10};
        for (int i = 0; i < arr2.length; i++) {
            if (arr2[i] % 2 == 0) {
                arr2[i] = arr2[i] / 2;
            } else {
                arr2[i] = arr2[i] * 2;
            }
        }
        //最好一个循环只做一件事
        for (int i = 0; i < arr2.length; i++) {
            System.out.println(arr2[i]);
        }
    }
}

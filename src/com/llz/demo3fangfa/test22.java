package com.llz.demo3fangfa;

public class test22 {
    public static void main(String[] args) {
        //解密密码，与21相反4
        int[] arr = {8, 3, 4, 6};
        //将数组反转
        for (int i = 0, j = arr.length - 1; i < j; i++, j--) {
            int temp = arr[i];
            arr[i] = arr[j];
            arr[j] = temp;
        }
        //将数组变回取模前，其中0，1，2，3，4需要加上10，而5~9不变
        //**********这一块注意
        for (int i = 0; i < arr.length; i++) {
            if (arr[i] <= 4 && arr[i] >= 0) {
                arr[i] = arr[i] + 10;
            }
        }
        for (int i = 0; i < arr.length; i++) {
            arr[i] = arr[i] - 5;
        }
        int finalnumber = 0;
        for (int i = 0; i < arr.length; i++) {
            finalnumber = finalnumber * 10 + arr[i];
        }
        System.out.println("解密后的密码是" + finalnumber);
    }
}

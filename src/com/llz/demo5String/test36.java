package com.llz.demo5String;

public class test36 {
    public static void main(String[] args) {
        int[] arr = {1, 2, 3, 4, 5};
        String s = arrToString(arr);
        System.out.println(s);
    }

    //定义方法拼接字符
    public static String arrToString(int[] arr) {
        if (arr == null) {
            return "";
        }
        if (arr.length == 0) {
            return "[]";
        }
        //判断子后就开始拼接
        //不是空字符串了
        String result = "[";
        for (int i = 0; i < arr.length; i++) {
            result += arr[i];
            if (i != arr.length - 1) {
                result += ", ";
            }
        }
        result += "]";
        return result;
    }
}

package com.llz.demo5String;

import java.util.Scanner;

public class test42 {
    public static void main(String[] args) {
        //使用StringBuilder的场景
        //1.字符串的拼接   2.字符串的反转
        //判断一个字符串是不是对称字符串
        Scanner sc = new Scanner(System.in);
        System.out.println("请输入一段字符串");
        String s=sc.next();
        //反转字符串
        StringBuilder sb=new StringBuilder(s);
        String s1=sb.reverse().toString();
        if(s.equals(s1)){
            System.out.println(s+"是对称字符串");
        }else{
            System.out.println(s+"不是对称字符串");
        }
        int[] arr={1,2,3,4,5,6};
        System.out.println(arrToString(arr));
    }
    //拼接字符串
    public static String arrToString(int[] num){
        StringBuilder sb = new StringBuilder();
        sb.append("[");
        for(int i=0;i<num.length;i++){
            if (i<num.length-1) {
                sb.append(num[i]+",");
            } else {
                sb.append(num[i]);
            }
        }
        sb.append("]");
        return sb.toString();
    }
}

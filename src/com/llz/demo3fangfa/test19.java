package com.llz.demo3fangfa;

import java.util.Random;

public class test19 {
    public static void main(String[] args) {
        //随即得到一个验证码：前四位是字母大写或小写，最后一位是数字
        //方法:在一堆没有规律的数据中抽取，可以将这些数据放到数组中，在随机抽取一个索引********

        Random r = new Random();
        char[] chs = new char[52];
        //添加数组****
        for (int i = 0; i < chs.length; i++) {
            if (i <= 25) {
                //添加小写字母
                chs[i] = (char) (97 + i);
            } else {
                //添加大写字母
                chs[i] = (char) (65 + i - 26);
            }
        }
        String result="";
        for (int i = 1; i < 5; i++) {
            int randomIndex = r.nextInt(chs.length);
            result=result+chs[randomIndex];
        }
        int number=r.nextInt(10);
        result=result+number;
        System.out.println(result);


        //将一个数组的数据复制到另一个数组
        int[] arr={1,2,3,4,5};
        int[] newArr=new int[arr.length];
        for (int i = 0; i < arr.length; i++) {
            newArr[i]=arr[i];
        }
        for (int i = 0; i < newArr.length; i++) {
            System.out.println(newArr[i]);
        }
    }
}

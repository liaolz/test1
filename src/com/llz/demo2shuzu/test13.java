package com.llz.demo2shuzu;

import java.util.Random;

public class test13 {
    public static void main(String[] args){
        //随机打乱数组的数据
        int[] arr1={1,2,3,4,5};
        Random r=new Random();
        for (int i = 0; i < arr1.length; i++) {
            //调换两个元素
            int randomIndex=r.nextInt(arr1.length);
            int temp=arr1[i];
            arr1[i]=arr1[randomIndex];
            arr1[randomIndex]=temp;
        }
        for (int i = 0; i < arr1.length; i++) {
            System.out.print(arr1[i]+"  ");
        }
    }
}

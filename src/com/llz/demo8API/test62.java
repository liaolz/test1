package com.llz.demo8API;

import java.util.Random;

public class test62 {
    public static void main(String[] args) {
        //给一个数组，打乱数据，定义二维数组
        //1.定义一个一维数组
        int[] tempArr={0,1,2,3,4,5,6,7,8,9,10,11,12,13,14,15};
        //2.打乱数组中的数据的顺序
        Random r=new Random();
        for (int i = 0; i < tempArr.length; i++) {
            int index=r.nextInt(tempArr.length);
            int temper=tempArr[i];
            tempArr[i]=tempArr[index];
            tempArr[index]=temper;
        }
        //3.定义一个二维数组
        int[][] data=new int[4][4];
        //4.给二维数组添加元素
        //遍历二维数组
        for (int i = 0; i < 4; i++) {
            for (int j = 0; j < 4; j++) {
                data[i][j]=tempArr[i*4+j];
               //也可以定义计数器 index++;
            }
        }
        for (int i = 0; i < data.length; i++) {
            for (int j = 0; j < data[i].length; j++) {
                System.out.print(data[i][j]+" ");
            }
            System.out.println();
        }
    }
}

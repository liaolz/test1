package com.llz.demo9suanfa;

public class test91 {
    public static void main(String[] args) {
        //选择排序
        //从0索引开始，拿着每一个索引上的元素跟后面的元素依次比较，小的放前面，大的放后面，，以此类推
        //第一轮结束后，最小的数据已经确认，第二轮从1索引开始比

        int[] arr = {2, 4, 5, 3, 1};

        //选择排序
      /*  //第一轮
        //从0索引上的数据，与后面一一比较
        for (int i = 1; i < arr.length; i++) {
            if(arr[0]>arr[i]){
                int temp=arr[0];
                arr[0]=arr[i];
                arr[i]=temp;
            }
        }*/


        //外循环：表示要循环几轮
        //i表示这一轮中，哪一个索引上的数据与后面比较并交换
        for (int i = 0; i < arr.length - 1; i++) {
            //内循环：比较并交换
            //拿着i和i后面的数据比较交换
            for (int j = i + 1; j < arr.length; j++) {
                if (arr[i] > arr[j]) {
                    int temp = arr[i];
                    arr[i] = arr[j];
                    arr[j] = temp;
                }
            }
        }

        printArr(arr);
    }

    private static void printArr(int[] arr) {
        for (int i = 0; i < arr.length; i++) {
            System.out.print(arr[i] + " ");
        }
        System.out.println();
    }
}

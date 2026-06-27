package com.llz.demo9suanfa;

public class test92 {
    public static void main(String[] args) {
        //插入排序
        //把数组当中0索引的元素到N索引的元素看成是有序的，把N+1索引的元素到最后一个当成是无序的
        //遍历无序的数据，将遍历的元素插入有序序列中适当的位置，如遇到相同的数据，插入后面     N的范围：0~最大索引

        int[] arr = {3, 44, 38, 5, 47, 15, 36, 26, 27, 2, 46, 4, 19, 50, 48};

        //先找到无需的那一组数据是从哪一个索引开始
        int startIndex = -1;
        for (int i = 0; i < arr.length - 1; i++) {
            if (arr[i] > arr[i + 1]) {
                //表示无序的那一组数据从哪一个索引开始
                startIndex = i + 1;
                break;
            }
        }


        //遍历从startIndex开始到最后一个元素，依次得到无需的那一组数据中的每一个元素
        //另一种写法，自己的
     /*   for (int i = startIndex; i < arr.length; i++) {
            int temNum = i;
            for (int j = temNum - 1; j >= 0; j--) {
                if (arr[temNum] < arr[j]) {
                    int temp = arr[temNum];
                    arr[temNum] = arr[j];
                    arr[j] = temp;
                    temNum = temNum - 1;
                }
            }
        }*/


        //遍历从startIndex开始到最后一个元素，依次得到无需的那一组数据中的每一个元素
        for (int i = startIndex; i < arr.length; i++) {
            //记录当前要插入的数据的索引
            int j = i;
            while (j > 0 && arr[j] < arr[j - 1]) {
                //交换位置
                int temp = arr[j];
                arr[j] = arr[j - 1];
                arr[j - 1] = temp;
                j--;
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

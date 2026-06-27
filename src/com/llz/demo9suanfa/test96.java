package com.llz.demo9suanfa;

import java.util.Arrays;

public class test96 {
    public static void main(String[] args) {
        //Arrays工具类,操作数组的

        //toString方法
        int[] arr={1,2,3,4,5,6,7,8,9};
        System.out.println(Arrays.toString(arr));//[1, 2, 3, 4, 5, 6, 7, 8, 9]

        //二分查找方法，数组中元素必须是有序的，并且还是升序的
        //元素存在返回索引，不存在返回  -插入点（假如有这个元素的位置）-1
        //减一：假如查找0，不存在，就会返回-0，有歧义，所以减一
        System.out.println(Arrays.binarySearch(arr,5));
        System.out.println(Arrays.binarySearch(arr,20));


        //新数组长度小于老数组长度时，会部分拷贝
        //当新数组长度等于时，会完全拷贝
        //大于时会在后面补上默认初始值
        int[] newArr1=Arrays.copyOf(arr,10);
        System.out.println(Arrays.toString(newArr1));

        //包头不包尾
        int[] newArr2=Arrays.copyOfRange(arr,0,5);
        System.out.println(Arrays.toString(newArr2));//[1, 2, 3, 4, 5]

        Arrays.fill(newArr2,10);
        System.out.println(Arrays.toString(newArr2));

        //sort：排序，默认给基本数据类型进行升序排序，使用快速排序
        int[] arr2={10,2,3,5,6,1,7,8,4,9};
        Arrays.sort(arr2);
        System.out.println(Arrays.toString(arr2));//[1, 2, 3, 4, 5, 6, 7, 8, 9, 10]

    }
}

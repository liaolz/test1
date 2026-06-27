package com.llz.demo9suanfa;

import java.util.Arrays;
import java.util.Comparator;

public class test97 {
    public static void main(String[] args) {
        //sort(数组，排序规则)
        //只能给引用数据类型排序
        //如果是基本数据类型就要变成其对应的包装类

        Integer[] arr={2,3,1,5,6,7,8,4,9};

        //第二个参数是接口，在调用时要传递接口的实现类对象，直接采用匿名内部类的方式，没必要创建一个类

        //底层：利用插入排序 + 二分查找的方式排序
        //默认把0索引的数据当成有序的序列，从1索引开始进行排序
        //遍历无序序列得到里面每一个元素，利用二分查找确定元素的位置，比较的规则就是方法体comparator
        //返回负数，继续与前面的数比较      返回正数，继续与后面的数比较     返回0，也与后面的比较
        //就是从小到大和从大到小的差别

        //参数o1：表示在无序序列中遍历得到的每一个元素
        //参数o2：表示有序序列的元素

        //根据返回值来确定排序规则（从小到大/从大到小）升序或降序
        Arrays.sort(arr,new Comparator<Integer>(){
            @Override
            public int compare(Integer o1, Integer o2) {
                return o1-o2;
            }
        });

        System.out.println(Arrays.toString(arr));

    }
}

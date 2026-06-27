package com.llz.demo12yinyongfangfa;

import java.util.Arrays;
import java.util.Comparator;

public class test131 {
    public static void main(String[] args) {
        //方法引用
        //把已经有的方法拿过来用，当作函数式接口中抽象方法的方法体
        //要求：1.引用处必须是函数式接口
        //2.被引用的方法必须已经存在，不存在要自己写
        //3.被引用的方法的形参和返回值需要和抽象方法保持一致
        //4.被引用的方法要满足当前的需求

        //创建一个数组，按倒序排列
        Integer[] arr={3,5,4,1,6,2};

        //匿名内部类
        Arrays.sort(arr,new Comparator<Integer>(){
            @Override
            public int compare(Integer o1, Integer o2) {
                return o2-o1;
            }
        });
        //System.out.println(Arrays.toString(arr));

        //lambda表达式
        Arrays.sort(arr,(o1,o2)->o2-o1);

        //方法引用
        //表示引用test131类中的subtraction方法
        //把这个方法当作抽象方法的方法体
        Arrays.sort(arr,test131::subtraction);

    }

    //可以是java写的，也可以是一些第三方的工具类
    public static int subtraction(int num1,int num2){
        return num2-num1;
    }
}

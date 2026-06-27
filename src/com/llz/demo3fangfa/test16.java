package com.llz.demo3fangfa;

public class test16 {
    public static void main(String[] args) {
        //复制数组
        int[] arr1 = {1, 2, 3, 4, 5, 6, 7, 8, 9};
        int[] arr2 = copyOFRange(arr1, 2, 6);
        for (int i = 0; i < arr2.length; i++) {
            System.out.print(arr2[i] + "  ");
        }

        System.out.println("  ");
        int number = 100;
        System.out.println("调用change方法前：" + number);//100
        change(number);
        System.out.println("调用change方法后：" + number);//100
        //传递基本数据类型时，传递的是真实的数据，形参改变不影响实参，若想改变需赋值改变。
        //传递引用数据类型时，传递的是地址值，形参改变会影响实参。
    }

    //从初始序列到末始序列，将数组拷贝
    //注意序列、循环
    //返回的是数组要是数组的格式
    public static int[] copyOFRange(int[] arr, int from, int to) {
        int[] newArr = new int[to - from];
        for (int i = 0; i < to - from; i++) {
            //newArr的序列需要注意
            newArr[i] = arr[from + i];
        }
        return newArr;
    }

    //方法进栈：先进后出
    public static void change(int number) {
        number = 200;
    }
}

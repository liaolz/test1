package com.llz.demo2shuzu;

public class test09 {
    public static void main(String[] args) {
        //获取数组里面的元素
        int[] arr = {1, 2, 3, 4, 5};
        int number = arr[2];

        System.out.println(number);
        //把数据存储到数组中
        arr[3] = 10;
        //一旦修改那么原来的数据就不会再存在
        System.out.println(arr[3]);

        //遍历数组
        //数组长度获取；数组名.length
        int sum = 0;
        for (int i = 0; i < arr.length; i++) {
           // System.out.println(arr[i]);
            sum+=arr[i];
        }
        System.out.println(sum);
        //快速生成数组遍历：  数组名.fori
       /* for (int i = 0; i < arr.length; i++) {
        }*/

        //动态初始化数组   整数类型默认初始化为0
        //小数类型默认初始化为0.0
        //字符类型默认初始化为'/u0000' 空格
        //布尔数据类型默认初始化为 false
        //引用数据类型默认初始化为 null
        int[] arr1=new int[5];

    }
}

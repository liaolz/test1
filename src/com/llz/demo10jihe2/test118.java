package com.llz.demo10jihe2;

public class test118 {
    public static void main(String[] args) {
        //可变参数
        //方法形参的个数是可以发生变化的
        //格式：int...args

        int sum = getSum(1, 2, 3, 4, 5, 6, 7, 8, 9,10);
        System.out.println(sum);

        //细节
        //1.在方法的形参中最多可以写一个可变参数，有多少参数就接收多少
        //2.在方法中，如果除了可变参数还有其它参数，可变参数要写在最后

    }

    //底层就是一个数组，java自己创建
    public static int getSum(int...args){
        //System.out.println(args);
        int sum = 0;

        for (int i : args) {
            sum += i;
        }
        return sum;
    }
}

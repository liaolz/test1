package com.llz.demo9suanfa;

public class test93 {
    public static void main(String[] args) {
        //快速排序
        //递归算法：方法中调用方法本身，c语言中的函数递归
        //递归一定要有出口，否则就会出现内存溢出

        //方法内部再次调用方法的时候，参数必须要更加靠近出口

        //例如求1~100的和
        //1~100的和=100+1~99的和
        //1~99的和=99+1~98的和
        //1~98的和=98+1~97的和
        //...
        //1~2的和=2+1~1的和
        //1~1的和=1（递归的出口）
        System.out.println(getSum(100));


        //求5的阶乘
        //5!=5*4!
        //4!=4*3!
        //3!=3*2!
        //2!=2*1!
        //1!=1(出口)
        System.out.println(getFactorial(5));

    }
    public static int getSum(int number){
        if(number == 1){
           return 1;
        }
        return number + getSum(number - 1);
    }
    public static int getFactorial(int number){
        if(number == 1){
            return 1;
        }
        return number * getFactorial(number - 1);
    }
}

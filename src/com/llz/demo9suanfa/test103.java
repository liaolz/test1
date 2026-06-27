package com.llz.demo9suanfa;

public class test103 {
    public static void main(String[] args) {
        //爬楼梯：有两种爬法，可以爬一个台阶，也可以爬两个台阶
        //问爬到20阶楼梯有多少种爬法

        //到20阶=到19阶+到18阶
        //到1阶有一种爬法
        //到第2阶有2种
        System.out.println(getCount(20));


        //假如还可以一次爬三个台阶
        //到20阶=到19阶+到18阶+到17阶
        System.out.println(getCount1(20));

    }
    public static int getCount(int n){
        if(n==1){
            return 1;
        }
        if(n==2){
            return 2;
        }
        return getCount(n-1)+getCount(n-2);
    }


    public static int getCount1(int n){
        if(n==1){
            return 1;
        }
        if(n==2){
            return 2;
        }
        if(n==3){
            return 4;
        }
        return getCount1(n-1)+getCount1(n-2)+getCount1(n-3);
    }
}

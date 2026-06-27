package com.llz.demo9suanfa;

public class test102 {
    public static void main(String[] args) {
        //有一堆桃子，猴子第一天吃了其中的一半，并且多吃了一个，此后猴子每天都吃当前剩下的一半并多吃一个
        //第10天，还没吃，发现刚好还剩一个，问最初有多少个桃子

        //反向递归
        //前一天的桃子=（后一天的桃子+1）*2
        System.out.println(getCount(10));
    }

    public static int getCount(int day) {
        //对天进行判断
        if (day <= 0 || day >= 11) {
            System.out.println("当前时间错误");
            return -1;
        }
        //出口
        if (day == 1) {
            return 1;
        } else {
            return (getCount(day - 1) + 1) * 2;
        }
    }
}

package com.llz.demo8API;

import java.math.BigInteger;
import java.util.Random;

public class test66 {
    public static void main(String[] args) {
        Random r=new Random();
        BigInteger bd1=new BigInteger(4,r);
        System.out.println(bd1);
        BigInteger bd2=new BigInteger("9999999999999");
        System.out.println(bd2);

        //静态方法获取，表示的范围小long类型，对-16~16进行了优化，提前创建了BigInteger的对象多次获取不会重新创建
        BigInteger bd5 = BigInteger.valueOf(10);
        BigInteger bd6 = BigInteger.valueOf(3);
        BigInteger bd7 = bd5.add(bd6);

        BigInteger[] arr = bd5.divideAndRemainder(bd6);
        System.out.println(arr.length);
        System.out.println(arr[0]);
        System.out.println(arr[1]);

        //返回最大的，没有创建新的对象
        BigInteger bd8 = bd5.max(bd6);

        //当超出范围时，会有错误
        BigInteger bd9 = BigInteger.valueOf(21666);
        int a=bd9.intValue();
        System.out.println(a);

        BigInteger bd=new BigInteger("27670116110564327424");
        System.out.println(bd);

    }
}

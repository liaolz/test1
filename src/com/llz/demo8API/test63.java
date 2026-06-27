package com.llz.demo8API;

public class test63 {
    public static void main(String[] args) {
        //常用ApI
        // System.out.println(Math.abs(-25));
        //System.out.println(Math.sqrt(142));
        System.out.println(System.currentTimeMillis());//当前时间毫秒形式，以时间原点为始
        long l = System.currentTimeMillis();
        int[] arr1 = {1, 2, 3, 4, 5, 6, 7, 8, 9};
        int[] arr2 = new int[5];
        //基本数据类型要保持数据类型一致，长度也不能超出范围，如果是引用数据类型可以将子类拷贝给父类
        System.arraycopy(arr1, 0, arr2, 0, 4);
        for (int i = 0; i < arr2.length; i++) {
            System.out.print(arr2[i] + " ");
        }

        Runtime r1 = Runtime.getRuntime();
        //  System.out.println(r1.availableProcessors());//16线程
        //System.out.println(r1.maxMemory()/1024/1024);
        // exec  shutdown:关机    "shutdown -s":默认一分钟后关机，-s-t 120：指定时间，120秒，-a取消关机 -r关机并重启·



    }
}

package com.llz.demo704;

public interface Inter {
    public default void show(){
        System.out.println("默认方法");
    }

    public static void show1(){
        System.out.println("静态方法");
    }

    public abstract void method();

    private void show3(){
        System.out.println("私有方法");//普通私有方法，给默认方法使用
    }
    private static void show4(){
        System.out.println("私有方法");//静态私有方法，给静态方法使用
    }
}

package com.llz.demo7duixiang2;

public class Animal {
    //用private修饰之后，子类就不能访问
    public void eat() {
        System.out.println("吃饭");
    }
    public void drink() {
        System.out.println("喝水");
    }
}

package com.llz.demo704;

public class InterImp implements Inter{

    @Override
    public void method() {
        System.out.println("重写");
    }

    @Override
    public void show() {
        System.out.println("重写默认方法");  //不用强制重写
    }

  //  @Override
    public void show2() {
        System.out.println("重写默认方法");  //不能重写
    }
}

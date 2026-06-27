package com.llz.demo704;

public class BasketballAthletes  extends Athletes{
    public BasketballAthletes() {
    }

    public BasketballAthletes(String name, int age) {
        super(name, age);
    }

    @Override
    public void study() {
        System.out.println("正在学习篮球");
    }
}

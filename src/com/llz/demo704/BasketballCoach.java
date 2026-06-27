package com.llz.demo704;

public class BasketballCoach extends Coach{
    public BasketballCoach() {
    }

    public BasketballCoach(String name, int age) {
        super(name, age);
    }

    @Override
    public void teacher() {
        System.out.println("正在教篮球");
    }
}

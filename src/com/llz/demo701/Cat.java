package com.llz.demo701;

public class Cat extends Animal {
    public Cat() {
    }

    public Cat(int age, String color) {
        super(age, color);
    }
    @Override
    public void eat(String food) {
        System.out.println(getAge()+"岁的"+getColor()+"颜色的猫在吃"+food);
    }
    public void catchMouse(){
        System.out.println("猫在抓老鼠");
    }
}

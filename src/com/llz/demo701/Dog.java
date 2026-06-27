package com.llz.demo701;

public class Dog extends Animal{
    public Dog() {
    }

    public Dog(int age, String color) {
        super(age, color);
    }
    @Override
    public void eat(String food) {
        System.out.println(getAge()+"岁的"+getColor()+"颜色的狗在吃"+food);
    }
    public void lookHome(){
        System.out.println("狗在看家");
    }
}

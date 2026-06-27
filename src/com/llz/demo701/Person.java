package com.llz.demo701;

public class Person {
    private String name;
    private int age;

    public Person() {
    }

    public Person(String name, int age) {
        this.name = name;
        this.age = age;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public int getAge() {
        return age;
    }

    public void setAge(int age) {
        this.age = age;
    }
    /*public void keepPet(Dog dog,String food) {
        System.out.println("年龄为"+getAge()+"岁的"+getName()+"养了一只"+dog.getColor()+"颜色的"+dog.getAge()+"岁的"+"狗");
        dog.eat(food);
    }
    public void keepPet(Cat cat,String food) {
        System.out.println("年龄为"+getAge()+"岁的"+getName()+"养了一只"+cat.getColor()+"颜色"+cat.getAge()+"岁的"+"猫");
        cat.eat(food);
    }*/
    //能接受所有动物
    public void keepPet(Animal animal,String food) {
        if(animal instanceof Cat c) {
            System.out.println("年龄为"+getAge()+"岁的"+getName()+"养了一只"+animal.getColor()+"颜色"+animal.getAge()+"岁的猫");
            c.eat(food);
        }else if(animal instanceof Dog d) {
            System.out.println("年龄为"+getAge()+"岁的"+getName()+"养了一只"+animal.getColor()+"颜色"+animal.getAge()+"岁的狗");
            d.eat(food);
        }else{
            System.out.println("没有这种动物");
        }
    }
}

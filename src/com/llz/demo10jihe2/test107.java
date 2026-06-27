package com.llz.demo10jihe2;

import java.util.ArrayList;

public class test107 {
    public static void main(String[] args) {
        //根据定义的继承体系，在测试类中定义一个方法，
        //要求：可以接收所有的猫，但不可以接收狗
        //可以接受所有的狗，但不可以接收猫
        //可以接受所有的动物
        ArrayList<PersianCat> list1 = new ArrayList<>();
        ArrayList<LihuaCat> list2 = new ArrayList<>();
        ArrayList<Teddy> list3 = new ArrayList<>();
        ArrayList<HuskyDog> list4 = new ArrayList<>();

    }
    public static void KeepPet(ArrayList<? extends Cat> list){
        for(int i=0;i<list.size();i++){
            Animal animal= (Animal) list.get(i);
            animal.eat();
        }
    }
}

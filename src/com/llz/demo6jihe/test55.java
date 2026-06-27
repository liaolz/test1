package com.llz.demo6jihe;

import java.util.ArrayList;

public class test55 {
    public static void main(String[] args) {
        //定义集合
        ArrayList<Phone> list = new ArrayList<>();
        //定义对象存到集合中
        Phone p1 = new Phone("小米", 1000);
        Phone p2 = new Phone("苹果", 8000);
        Phone p3 = new Phone("锤子", 2999);

        //这里面存的是地址值
        list.add(p1);
        list.add(p2);
        list.add(p3);

        //判断并返回
        ArrayList<Phone> resultList = getPhone(list);
        for (int i = 0; i < resultList.size(); i++) {
            Phone p = resultList.get(i);
            System.out.println(p.getBrand() + "," + p.getPrice());
        }
    }

    //定义方法将价格低于3000的手机信息打印
    //如果要返回多个数据，可以先把这些数据放到一个容器中，数组、集合
    public static ArrayList<Phone> getPhone(ArrayList<Phone> list) {
        //定义一个集合，用来存储手机价格低于3000的手机
        ArrayList<Phone> phoneList = new ArrayList<>();
        for (int i = 0; i < list.size(); i++) {
            if (list.get(i).getPrice() < 3000) {
                phoneList.add(list.get(i));
            }
        }
        return phoneList;
    }
}

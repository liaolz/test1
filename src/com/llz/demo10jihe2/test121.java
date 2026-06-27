package com.llz.demo10jihe2;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Random;

public class test121 {
    public static void main(String[] args) {
        //班级里有N个学生，要求被点到的学生不会再被点到，但所有学生都被点完了要开启第二轮点名

        //1.定义集合
        ArrayList<String> list1 = new ArrayList<>();
        //2.添加元素
        Collections.addAll(list1, "范闲", "范建", "范统", "杜子腾", "杜琪燕", "宋合泛", "侯隆藤", "朱益群", "朱穆朗玛峰", "袁名暧");
        //创建一个临时的集合，用来存储已经点到的学生姓名
        ArrayList<String> list2 = new ArrayList<>();
        //外循环表示第几轮
        for (int i = 1; i <= 10; i++) {
            System.out.println("------------这是第" + i + "轮---------------");
            //3.随机点名
            Random r = new Random();
            int count = list1.size();
            //第一次随机：i=0 size=10
            //第二次随机：i=1 size=9
            //第三次随机：i=2 size=8
            //第四次随机：i=3 size=7
            //第五次随机：i=4 size=6
            //第六次随机：i=5 size=5
            for (int j = 0; j < count; j++) {
                //但是还是有缺陷，每次删除，集合的长度都会发生变化，都会减少一，所以不会删完全部的元素
                int index = r.nextInt(list1.size());
                System.out.println(list1.get(index));
                //删除的时候，还是会有重复，每次删除相当于每次都创建了一个集合
                list2.add(list1.get(index));
                list1.remove(index);
            }
            //此时表示第一轮已经结束
            list1.addAll(list2);
            list2.clear();
        }


    }
}

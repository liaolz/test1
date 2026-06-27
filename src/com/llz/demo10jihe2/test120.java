package com.llz.demo10jihe2;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Random;

public class test120 {
    public static void main(String[] args) {
        //N个学生，随机点名

        //1.定义集合
        ArrayList<String> list = new ArrayList<>();
        //2.添加元素
        Collections.addAll(list,"范闲","范建","范统","杜子腾","杜琪燕","宋合泛","侯隆藤","朱益群","朱穆朗玛峰","袁名暧");
        //3.随机点名
        Random r = new Random();
        int index = r.nextInt(list.size());
        System.out.println(list.get(index));

        Collections.shuffle(list);
        System.out.println(list.get(0));



        //N个学生，随机点名，要求男生的概率是：70%   女生的概率是30%
        //概率解决：可以在集合中定义7个1  3个0分别表示男生和女生，再抽取，1则在男生中再随机抽取，0则在女生中抽
        //1.创建集合
        ArrayList<Integer> list1 = new ArrayList<>();
        //2.添加元素
        Collections.addAll(list1,1,1,1,1,1,1,1);
        Collections.addAll(list1,0,0,0);
        //3.打乱集合
        Collections.shuffle(list1);
        //4.随机抽取
        int i = r.nextInt(list1.size());
        int number=list1.get(i);
        System.out.println(number);
        //5.创建两个集合，分别存储男生和女生
        ArrayList<String> boyList = new ArrayList<>();
        ArrayList<String> girlList = new ArrayList<>();
        Collections.addAll(boyList,"范闲","范建","范统","杜子腾","宋合泛","侯隆藤","朱益群","朱穆朗玛峰");
        Collections.addAll(girlList,"杜琪燕","袁名暧","李彩","田密密");
        Collections.shuffle(boyList);
        Collections.shuffle(girlList);
        //6.根据抽取的数字，从男生或女生从抽取
        if(number==1){
            int i1 = r.nextInt(boyList.size());
            System.out.println(boyList.get(i1));
        }else{
            int i1 = r.nextInt(girlList.size());
            System.out.println(girlList.get(i1));
        }


    }
}

package com.llz.demo10jihe2;

import java.util.Arrays;

/*
       当在定义一个类时，如果不确定类型，那么这个类就可以定义成泛型类
 */
public class MyArrayList <E>{
    Object[] obj=new Object[10];
    int size;

    //E表示不确定的类型  e表示形参的名字，变量
    public boolean add(E e){
        obj[size]=e;
        size++;
        return true;
    }

    //根据索引获取元素
    public E get(int index){
        //底层多了类型转换
        return (E)obj[index];
    }

    @Override
    public String toString() {
        return Arrays.toString(obj);
    }
}

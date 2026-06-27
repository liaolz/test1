package com.llz.demo10jihe2;

public class test3 {
    public static void main(String[] args) {
        //ArrayList:底层是数组结构   因此查询比较快
        //利用空参构造创建的集合，在底层创建一个默认长度为0的数组 elementData
        //当第一次添加元素时，会创建一个默认长度为10的数组 size记录的是元素的个数、下次存入的位置
        //当长度为1-的数组存满之后会扩容1.5倍
        //如果一次添加多个元素，1.5倍存不下，则创建新的数组的长度以实际为准

        //LinkedList:底层是双链表结构   因此增删快，同时对首尾操作快
        //包含对首尾操作的方法：addFirst、addLast、getFirst、getLast、removeFirst、removeLast


        //迭代器底层原理
        //底层有个内部类，表示迭代器对象 Itr()
        //包含一个expectedModCount变量，表示集合变化（增加、修改）的次数
        //在next方法中，会先判断expectedModCount是否等于modCount,即集合在是否在迭代器中被修改过没有
        //如果不等，会抛出ConcurrentModificationException异常
        //因此在使用迭代器和增强for遍历时，不要用集合的方法修改元素
        //hasNext方法就是光标与集合长度的比较，是否相等


    }
}

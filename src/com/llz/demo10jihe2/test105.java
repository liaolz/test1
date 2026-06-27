package com.llz.demo10jihe2;

import java.util.*;

public class test105 {
    public static void main(String[] args) {
        //List系列：有序，可重复，有索引    除了collection里面的方法，还多了关于索引的方法
        //在指定的位置插入元素   删除指定索引处的元素    修改指定索引处的元素  获取指定索引处的元素

        List<String> list = new ArrayList<String>();
        list.add("aaa");
        list.add("bbb");
        list.add("ccc");
        list.add("ddd");

        //根据索引添加
        //原来索引的元素会依次往后移
        list.add(1, "aaa");

        //删除元素
        //删除有两个重载的方法，会优先调用和实参和形参相同的方法
        //当集合里存储的是Integer类型时，删除元素时只写数字默认删除的是索引，要想删除元素可以手动装箱或者删前一个索引
        list.remove(1);

        //System.out.println(list);


        //list的遍历方式
        //迭代器遍历 列表迭代器遍历 增强for遍历 Lambda表达式遍历 普通for遍历
        //1.迭代器
        Iterator<String> it = list.iterator();
        while (it.hasNext()) {
            System.out.println(it.next());
        }
        //2.增强for
        for (String s : list) {
            System.out.println(s);
        }
        //3.Lambda表达式
        //forEach方法就是一个遍历循环，依次得到每一个元素，并传递给accept方法
        list.forEach(s -> System.out.println(s));
        //4.普通for
        for (int i = 0; i < list.size(); i++) {
            System.out.println(list.get(i));
        }


        //5.列表迭代器遍历
        //包含 hasNext() next() remove() add()
        //还有与next对立的hasPrevious() previous() 从后往前遍历，但是有局限性，必须要先从前往后遍历一遍之后才可以使用

        //额外有添加的方法
        ListIterator<String> listIt = list.listIterator();
        while (listIt.hasNext()) {
            if ("bbb".equals(listIt.next())) {
                listIt.add("ggg");
            }
            System.out.println(listIt.next());
        }


        //迭代器遍历：当在遍历的过程中想要删除元素，就使用
        //列表迭代器：当在遍历的过程中想要添加元素，就使用列表迭代器
        //增强for、Lambda表达式：仅仅想要遍历
        //普通for：想要对索引进行操作


    }
}

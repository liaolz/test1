package com.llz.demo10jihe2;

import java.util.Iterator;
import java.util.TreeSet;

public class test110 {
    public static void main(String[] args) {
        //TreeSet
        //不重复 无索引 可排序
        //可排序：按照元素默认规则排序  从小到大
        //底层基于红黑树，增删改查性能好
        TreeSet<Integer> ts = new TreeSet<Integer>();

        //对于字符串、字符类型，按照字符在Ascii码表排序
        //字符比较多的时候，从第一个字符开始比较，与长度无关，
        Student s1 = new Student("zhangsan", 23);
        Student s2 = new Student("lisi", 24);
        Student s3 = new Student("wangwu", 25);

        //TreeSet的两种比较规则
        //1. 默认排序：Javabean类实现Comparable接口指定比较规则
        //在Student类中实现Comparable接口，指定比较规则
        TreeSet<Student> ts2 = new TreeSet<>();
        ts2.add(s3);
        ts2.add(s2);
        ts2.add(s1);

        //2.比较器排序：创建TreeSet对象的时候，传递比较器Comparator制定规则
        //默认使用第一种排序规则
        TreeSet<String> ts3 = new TreeSet<>(
            //o1:表示当前要添加的元素
            //o2:表示已经存在的元素
            //返回值：负数表示当前要添加的元素是小的，存左边
            //正数表示当前要添加的元素是大的，存右边
            //0表示当前添加的元素已经存在，不存

            ( o1,  o2)-> {
                int i = o1.length() - o2.length();
                i = i == 0 ? o1.compareTo(o2) : i;
                return i;
            }
        );

        //当两种方式同时存在，以第二种 比较器排序为准


        ts.add(4);
        ts.add(2);
        ts.add(3);
        ts.add(1);
        ts.add(5);

        System.out.println(ts);
        System.out.println("-----------");

        Iterator<Integer> it = ts.iterator();
        while (it.hasNext()) {
            System.out.println(it.next());
        }

        for (Integer t : ts) {
            System.out.println(t);
        }

        ts.forEach(i -> System.out.println(i));

    }
}

package com.llz.demo10jihe2;

import java.util.TreeSet;

public class test111 {
    public static void main(String[] args) {
        //创建学生对象，按总分排，语数英年龄姓名的字母

        //1.先创建学生对象
        Student01 s1 = new Student01("zhangsan",23,90,99,50);
        Student01 s2 = new Student01("lisi",24,90,98,50);
        Student01 s3 = new Student01("wangwu",25,95,100,30);
        Student01 s4 = new Student01("zhaoliu",26,60,99,70);
        Student01 s5 = new Student01("qianqi",26,70,80,70);

        //2.创建集合
        TreeSet<Student01> ts=new TreeSet<>();
        ts.add(s1);
        ts.add(s2);
        ts.add(s3);
        ts.add(s4);
        ts.add(s5);

        //3。打印
        //System.out.println(ts);
        for (Student01 t : ts) {
            System.out.println(t);
        }



        //集合的使用场景
        //想要集合中的元素可重复：用ArrayList，基于数组
        //集合中增删操作多：用LinkedList，基于链表
        //想要对集合中的元素去重：用HashSet，基于哈希表
        //想要对集合去重，并且保存存和取的顺序：用LinkedHashSet，基于哈希表和双链表
        //想要对集合中的元素排序：用TerrSet，基于红黑树
        //底层都是基于map实现的


    }
}

package com.llz.demo10jihe2;

import java.util.HashMap;
import java.util.Map;
import java.util.Set;

public class test113 {
    public static void main(String[] args) {
        //HashMap
        //特点都是由键来决定的：无序， 不重复， 无索引
        //和HashSet一样底层都是哈希表
        //哈希值是由键计算得来的，不同的是当计算得到的哈希值一样，比较键的时候，假如一样就会覆盖


        //创建一个HashMap集合，键是学生对象，值是籍贯，遍历，学生姓名和年龄相同则是同一个学生
        //1.先创建HashMap集合
        HashMap<Student02,String> map = new HashMap<>();

        //2.创建学生对象
        Student02 s1 = new Student02("zhangsan",23);
        Student02 s2 = new Student02("lisi",24);
        Student02 s3 = new Student02("wangwu",25);
        Student02 s4 = new Student02("wangwu",25);

        //3.添加元素
        map.put(s1,"江苏");
        map.put(s2,"浙江");
        map.put(s3,"福建");
        map.put(s4,"山东");

        //4.遍历
        Set<Student02> keys = map.keySet();
        for (Student02 key : keys) {
            System.out.println(key+"="+map.get(key));
        }

        System.out.println("------------------");

        Set<Map.Entry<Student02, String>> entries = map.entrySet();
        for (Map.Entry<Student02, String> entry : entries) {
            Student02 key = entry.getKey();
            String value = entry.getValue();
            System.out.println(key+"="+value);
        }

        System.out.println("-------------------");

        map.forEach((key,value)-> System.out.println(key+"="+value));

    }
}

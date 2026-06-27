package com.llz.demo10jihe2;

import java.util.Comparator;
import java.util.TreeMap;

public class test116 {
    public static void main(String[] args) {
        //TreeMap
        //底层和TreeSet一样，都是红黑树结构
        //由键决定，不重复， 无索引，可排序
        //对键进行排序，默认按照键的从大到小进行排序，也可以自定义
        //1.对应的javabean实现Comparable接口制定规则   2.创建集合的时候传递Comparator比较器对象，指定比较规则(第二种规则等级高)

        //键表示整数id，值表示商品名称，按照升序和降序排列
        //Integer Double 默认情况下都是按照升序排列
        //String按照字母在ASCII码表中对应的数字升序排列
        TreeMap<Integer, String> treeMap = new TreeMap<>(new Comparator<Integer>() {
            @Override
            public int compare(Integer o1, Integer o2) {
                return o2.compareTo(o1);
            }
        });

        treeMap.put(2, "苹果");
        treeMap.put(1, "月饼");
        treeMap.put(3, "农夫水泉");
        treeMap.put(4, "可乐可口");
        treeMap.put(5, "六个核弹");

        System.out.println(treeMap);

        //键表示学生对象，值表示籍贯，按照学生年龄的升序排列，年龄一样按照姓名的字母排序
        TreeMap<Student03,String> tm=new TreeMap<>();

        Student03 s1=new Student03("zhangsan",23);
        Student03 s2=new Student03("lisi",24);
        Student03 s3=new Student03("wangwu",25);

        tm.put(s1,"江苏");
        tm.put(s2,"湖南");
        tm.put(s3,"北京");

        System.out.println(tm);



        //双列集合的使用
        //HashMap:优先选择，效率高
        //LinkedHashMap:要求有序
        //TreeMap：要求可以排序

    }
}

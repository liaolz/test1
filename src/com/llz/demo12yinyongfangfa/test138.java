package com.llz.demo12yinyongfangfa;

import java.util.ArrayList;
import java.util.Arrays;

public class test138 {
    public static void main(String[] args) {
        //创建集合添加学生对象
        //要求：把姓名和年龄拼接到一起：张三-23的字符串，并放到数组中

        //1.先创建学生对象，并添加到集合中
        ArrayList<Student> list = new ArrayList<>();
        Student s1=new Student("zhangsan,23");
        Student s2=new Student("lisi,24");
        Student s3=new Student("wangwu,25");
        list.add(s1);
        list.add(s2);
        list.add(s3);
        //2.拼接并放到数组中
        //可以在重写的toString里面
        String[] arr = list.stream().map(Student::toString).toArray(String[]::new);
        System.out.println(Arrays.toString(arr));


    }
    public static String concatenate(Student s){
        return s.getName()+"-"+s.getAge();
    }
}

package com.llz.demo12yinyongfangfa;

import java.util.ArrayList;
import java.util.Arrays;

public class test137 {
    public static void main(String[] args) {
        //创建集合，添加学生对象
        //要求获取姓名并放到数组当中

        //1.先创建学生对象，并放到数组中
        ArrayList<Student> list = new ArrayList<>();
        Student s1=new Student("zhangsan,23");
        Student s2=new Student("lisi,24");
        Student s3=new Student("wangwu,25");
        list.add(s1);
        list.add(s2);
        list.add(s3);
        //2.获取姓名并放到数组中
        //String[] arr = list.stream().map(test137::getName).toArray(String[]::new);
        //类名：：方法名   被引用的方法形参是跟抽象方法第二个参数后面的保持一致
        //对象：：方法名
        String[] arr = list.stream().map(Student::getName).toArray(String[]::new);
        System.out.println(Arrays.toString(arr));


        //1.先思考现在是否有一个方法符合当前需求
        //2.如果有是否满足引用的规则
        //静态：类名：：方法名
        //成员方法：类名：：方法名（只能在本类中）   对象名：：方法名
        //构造方法：类名：：new
        //3.

    }
    public static String getName(Student s) {
        return s.getName();
    }
}

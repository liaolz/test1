package com.llz.demo7duixiang2;

import java.util.ArrayList;

public class test56 {
    public static void main(String[] args) {
        Student01 s1 = new Student01();
        s1.setName("zhangsan");
        s1.setAge(18);
        s1.setGender("男");
        // s1.teacherName="llz";
        //static 修饰的也可以直接用类名调用，最好用类名调用
        //静态方法：
        Student01.teacherName = "llz";

        /*
        静态方法中没有this关键字
        静态方法中只能访问静态
        非静态方法可以访问所有
         */
        Student02.teacherName = "llz";
        Student02 ss1 = new Student02();
        ss1.name = "zhangsan";
        ss1.age = 18;
        ss1.show1();

        System.out.println("-----------");

        Student02 ss2 = new Student02();
        ss2.name = "lisi";
        ss2.age = 18;
        ss2.show1();


        //测试工具类
        //不需要创建对象，static修饰应用

       /* int[] arr = {1, 2, 3, 4, 5};
        String str = ArrayUtil.printArr(arr);
        System.out.println(str);
        double[] arr1 = {1.5, 3.7, 4.9, 5.8, 6.6};
        double avg = ArrayUtil.getAverage(arr1);
        System.out.println(avg);        */

        //学生类工具类求年龄最大值
        ArrayList<Student01> students = new ArrayList<>();
        Student01 s2=new Student01("zhangsan",20,"男");
        Student01 s3=new Student01("lisi",21,"男");
        Student01 s4=new Student01("wangwu",22,"女");
        students.add(s2);
        students.add(s3);
        students.add(s4);
        int maxAge=StudentUtil.getMaxAge(students);
        System.out.println(maxAge);
    }
}

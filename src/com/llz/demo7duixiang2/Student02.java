package com.llz.demo7duixiang2;

public class Student02 {
    String name;
    int age;
    static String teacherName;

    //this表示调用者的地址
    public void show1(Student02 this) {    //虚拟机给this赋值，不能手动赋值
        System.out.println(name + ", " + age
                + ", " +teacherName);
    }
    public static void method(){
        System.out.println("静态方法");
        // System.out.println(this.name);
        //this.show1();
    }
}

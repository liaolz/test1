package com.llz.demo4duixiang;

public class Student1 {
    //private修饰的成员只能在本类中访问
    private String name;
    private int age;

    //构造方法；如果定义了构造方法，系统将不会提供默认的空参构造，需要自己写
    //因此两个都写
    //空参构造
    public Student1() {

    }

    //有参构造
    public Student1(String name, int age) {
        this.name = name;
        this.age = age;
    }


    //set方法给成员变量赋值
    //就近原则；谁离我近我就用谁
    //this关键字；区分成员变量和局部变量
    public void setAge(int age) {
        if (age < 0) {
            System.out.println("false");
        } else {
            this.age = age;
        }
    }

    //get方法对外提供成员变量的
    public int getAge() {
        return age;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }
}

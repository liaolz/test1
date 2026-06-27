package com.llz.demo7duixiang2;

public class Student01 {
    private String name;
    private int age;
    private String gender;
    //static 关键字：静态，可以修饰成员方法、成员变量
    //优先于对象出现，static修饰的在静态区中，共享的，不属于对象，属于类
    public static String teacherName;

    public Student01() {
    }

    public Student01(String name, int age, String gender) {
        this.name = name;
        this.age = age;
        this.gender = gender;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public int getAge() {
        return age;
    }

    public void setAge(int age) {
        this.age = age;
    }

    public String getGender() {
        return gender;
    }

    public void setGender(String gender) {
        this.gender = gender;
    }
    public void show(){
        System.out.println(name+","+age+","+gender+","+teacherName);
    }
}

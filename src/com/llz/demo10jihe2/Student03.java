package com.llz.demo10jihe2;

public class Student03 implements Comparable<Student03>{
    private String name;
    private int age;

    public Student03() {
    }

    public Student03(String name, int age) {
        this.name = name;
        this.age = age;
    }

    /**
     * 获取
     * @return name
     */
    public String getName() {
        return name;
    }

    /**
     * 设置
     * @param name
     */
    public void setName(String name) {
        this.name = name;
    }

    /**
     * 获取
     * @return age
     */
    public int getAge() {
        return age;
    }

    /**
     * 设置
     * @param age
     */
    public void setAge(int age) {
        this.age = age;
    }

    public String toString() {
        return "Student03{name = " + name + ", age = " + age + "}";
    }

    @Override
    public int compareTo(Student03 o) {
        int i=this.getAge()-o.getAge();
        i=i==0?this.getName().compareTo(o.getName()):i;
        //this:表示当前要添加的元素
        //o:表示已经存在的元素
        //返回值：负数表示当前要添加的元素是小的，存左边
        //正数表示当前要添加的元素是大的，存右边
        return i;
    }
}

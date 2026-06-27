package com.llz.demo8API;

import java.util.Arrays;
import java.util.Objects;
import java.util.StringJoiner;

public class Person implements Cloneable {
    //如果一个接口里面没有抽象方法，就表示当前接口是一个标记型接口，    一旦实现Cloneable，就表示当前对象可以被克隆，没有实现就不可以被克隆
    private String name;
    private int age;
    private int[] data;

    public Person() {
    }

    public Person(String name, int age, int[] data) {
        this.name = name;
        this.age = age;
        this.data = data;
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

    public int[] getData() {
        return data;
    }

    public void setData(int[] data) {
        this.data = data;
    }

    @Override
    public String toString() {
        return "Person{" +
                "name='" + name + '\'' +
                ", age=" + age +
                ", data=" + arrToString() +
                '}';
    }

    public String arrToString(){
        StringJoiner joiner = new StringJoiner(",","[","]");
        for (int i = 0; i < data.length; i++) {
            joiner.add(data[i] + "");
        }
        return joiner.toString();
    }

    @Override
    //重写之后比较的是内部的属性值
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;
        Person person = (Person) o;
        return age == person.age && Objects.equals(name, person.name) && Objects.deepEquals(data, person.data);
    }

    @Override
    public int hashCode() {
        return Objects.hash(name, age, Arrays.hashCode(data));
    }

    @Override
    protected Object clone() throws CloneNotSupportedException {
        //调用父类中的clone方法，

        //浅克隆:基本数据类型拷贝数据，引用数据类型把地址拷贝过来
        //return super.clone();

        //深克隆：基本数据类型拷贝，字符串串池复用地址，引用数据类型创建新的
        //先创建新的数组
        int[] newData = new int[data.length];
        //拷贝数组中的数据
        for (int i = 0; i < data.length; i++) {
            newData[i] = data[i];
        }
        //调用父类中的方法克隆对象
        Person person=(Person)super.clone();
        //替换克隆对象中数组的地址值
        person.data=newData;
        return person;
    }
}

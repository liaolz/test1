package com.llz.demo15IO;

import java.io.*;
import java.util.ArrayList;

public class test168 {
    public static void main(String[] args) throws IOException, ClassNotFoundException {
        //将自定义对象序列化到文件中，但是由于对象个数不确定，反序列化怎么读取

        //不清楚有多少个，直接定义到集合中

        //序列化多个对象
        Student s1 = new Student("zhangsan", 23, "南京");
        Student s2 = new Student("lisi", 24, "南京");
        Student s3 = new Student("wangwu", 25, "南京");

        ArrayList<Student> list = new ArrayList<>();
        list.add(s1);
        list.add(s2);
        list.add(s3);

        ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream("b.txt"));
        oos.writeObject(list);
        oos.close();

        //创建反序列化流的对象
        ObjectInputStream ois = new ObjectInputStream(new FileInputStream("b.txt"));
        //读取数据
        ArrayList<Student> newlist = (ArrayList<Student>) ois.readObject();
        System.out.println(newlist);

        ois.close();


    }
}

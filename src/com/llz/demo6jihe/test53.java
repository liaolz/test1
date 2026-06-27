package com.llz.demo6jihe;

import java.util.ArrayList;
import java.util.Scanner;

public class test53 {
    public static void main(String[] args) {
        //创建集合
        ArrayList<Student> list = new ArrayList<>();

      /*  //添加对象
        Student s1 = new Student("zhangsan", 20);
        Student s2 = new Student("lisi", 21);
        Student s3 = new Student("wangwu", 22);
        list.add(s1);
        list.add(s2);
        list.add(s3);

        //遍历打印
        for (int i = 0; i < list.size(); i++) {
            Student student = list.get(i);
            System.out.println(student.getName() + " " + student.getAge());
        }*/
        //键盘录入学生信息
        Scanner sc = new Scanner(System.in);
        for (int i = 0; i < 3; i++) {
            //假如把创建学生对象放到外面，结果只有最后的数据
            //地址值
            Student s = new Student();
            System.out.println("请输入姓名");
            s.setName(sc.next());
            System.out.println("请输入年龄");
            s.setAge(sc.nextInt());
            //把学生对象添加到集合
            list.add(s);
        }
        for (int i = 0; i < list.size(); i++) {
            Student s = list.get(i);
            System.out.println(s.getName()+", "+s.getAge());
        }
    }
}

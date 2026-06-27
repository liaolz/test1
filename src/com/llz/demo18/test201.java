package com.llz.demo18;

import java.lang.reflect.InvocationTargetException;

public class test201 {
    public static void main(String[] args) throws ClassNotFoundException, NoSuchMethodException, InvocationTargetException, InstantiationException, IllegalAccessException {
        //反射:反射允许对封装类的字段，方法和构造函数的信息进行编程访问
        //即成员变量，成员方法，构造方法
        //就是获取类的所有成员变量，成员方法，构造方法，并且解剖，得到这些的所有信息

        //获取class对象
        //1.Class.forName(全类名)  源代码阶段
        //2.类名.class    加载阶段
        //3.对象.getClass();   运行阶段

        //1.全类名：包名+类名
        //常用
        Class clazz1 = Class.forName("com.llz.demo18.Student");
        //System.out.println(clazz1);

        //2.
        //作为参数进行传递
        Class clazz2 = Student.class;
        //System.out.println(clazz1 == clazz2);

        //3.
        //当已经有对象时使用
        Student s=new Student();
        Class clazz3 = s.getClass();
        //System.out.println(clazz1 == clazz3);



        //反射：1.获取一个类里面的所有信息，获取之后，再执行其他操作
        //2.结合配置文件，动态创建对象并调用方法


    }
}

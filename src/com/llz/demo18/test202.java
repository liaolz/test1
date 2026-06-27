package com.llz.demo18;

import java.lang.reflect.Constructor;
import java.lang.reflect.InvocationTargetException;

public class test202 {
    public static void main(String[] args) throws InvocationTargetException, InstantiationException, IllegalAccessException, ClassNotFoundException, NoSuchMethodException {
        //成员变量，成员方法，构造方法， 每一个都用一个类表示，相应的对象
        //Class(class)  Constructor  Field  Method

        //反射获取构造方法  Constructor
        //1.获取class字节码文件对象
        Class clazz1 = Class.forName("com.llz.demo18.Student");
        //2.获取构造方法
//        Constructor[] cons1 = clazz1.getConstructors();
//        for (Constructor constructor : cons1) {
//            System.out.println(constructor);
//        }
//        Constructor[] cons = clazz1.getDeclaredConstructors();
//        for (Constructor con : cons) {
//            System.out.println(con);
//        }
        Constructor con1 = clazz1.getDeclaredConstructor();
        //参数要和构造方法保持一致
        Constructor con2 = clazz1.getDeclaredConstructor(String.class,int.class);
//        System.out.println(con1);
//        System.out.println(con2);

        //可以获取到构造方法的权限修饰符，返回int类型
//        int modifiers = con2.getModifiers();
//        System.out.println(modifiers);
//        Parameter[] parameters = con2.getParameters();
//        for (Parameter parameter : parameters) {
//            System.out.println(parameter);
//        }

        //虽然获取出来了，但还是private不能使用
        //con2.setAccessible(true);
        //暴力反射：表示临时取消权限校验
        Student stu = (Student)con2.newInstance("张三", 23);
        System.out.println(stu);

    }
}

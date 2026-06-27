package com.llz.demo18;

import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.lang.reflect.Parameter;

public class test204 {
    public static void main(String[] args) throws ClassNotFoundException, NoSuchMethodException, InvocationTargetException, IllegalAccessException {
        //反射获取成员方法，Method
        //1.获取class字节码文件对象
        Class clazz = Class.forName("com.llz.demo18.Student");

        //2.获取成员方法(包含父类中的所有公共方法)
//        Method[] methods = clazz.getMethods();
//        for (Method method : methods) {
//            System.out.println(method);
//        }
        //获取所有方法（只有子类的，没有父类的）
//        Method[] methods = clazz.getDeclaredMethods();
//        for (Method method : methods) {
//            System.out.println(method);
//        }

        //后面要有形参类型，方法的重载
        Method eat = clazz.getDeclaredMethod("eat", String.class);
        System.out.println(eat);

        //获取方法修饰符
        int modifiers = eat.getModifiers();
        System.out.println(modifiers);

        //获取方法的名字
        String name = eat.getName();
        System.out.println(name);

        //获取方法的形参
        Parameter[] parameters = eat.getParameters();
        for (Parameter parameter : parameters) {
            System.out.println(parameter);
        }

        //获取方法的异常
        Class[] exceptionTypes = eat.getExceptionTypes();
        for (Class exceptionType : exceptionTypes) {
            System.out.println(exceptionType);
        }

        //运行方法
        Student s=new Student();
        eat.setAccessible(true);
        //参数一：方法的调用者，参数二：表示方法的参数
        //还可以获取返回值
        eat.invoke(s,"汉堡包");

    }
}

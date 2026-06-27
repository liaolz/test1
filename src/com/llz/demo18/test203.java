package com.llz.demo18;

import java.lang.reflect.Field;

public class test203 {
    public static void main(String[] args) throws ClassNotFoundException, NoSuchFieldException, IllegalAccessException {
        //反射获取成员变量 Field
        //1.获取class字节码文件对象
        Class clazz = Class.forName("com.llz.demo18.Student");

        //2.获取成员变量
//        Field[] fields = clazz.getFields();
//        for (Field f : fields) {
//            System.out.println(f);
//        }
//        Field[] fields = clazz.getDeclaredFields();
//        for (Field field : fields) {
//            System.out.println(field);
//        }
        Field name = clazz.getDeclaredField("name");
        System.out.println(name);

        //获取权限修饰符
        int modifiers = name.getModifiers();
        System.out.println(modifiers);

        //获取成员变量的名字
        String n = name.getName();
        System.out.println(n);

        //获取成员变量的数据类型
        Class<?> type = name.getType();
        System.out.println(type);

        //获取成员变量记录的值
        name.setAccessible(true);
        Student s=new Student("zhangsan",23);
        Object value = name.get(s);
        System.out.println(value);

        //修改成员变量的值
        name.set(s,"lisi");
        System.out.println(s);

    }
}

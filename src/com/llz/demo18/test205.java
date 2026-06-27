package com.llz.demo18;

import java.io.BufferedWriter;
import java.io.FileWriter;
import java.io.IOException;
import java.lang.reflect.Field;

public class test205 {
    public static void main(String[] args) throws IOException, IllegalAccessException {
        //对于任何一个类，都可以把对象所有的字段名和值保存到文件中去

        Student2 s=new Student2("小A",23,"女",168.5,"睡觉");
        Teacher t=new Teacher("播妞",10000);

        saveObject(t);

    }

    private static void saveObject(Object obj) throws IOException, IllegalAccessException {
        //1.获取class字节码文件对象
        Class clazz = obj.getClass();

        //2.获取所有成员变量
        Field[] fields = clazz.getDeclaredFields();

        //3.写入文件中
        BufferedWriter bw = new BufferedWriter(new FileWriter("D:\\idea\\test\\test1\\src\\com\\llz\\test18\\context.txt"));
        for (Field field : fields) {
            field.setAccessible(true);
            //获取变量的名字和值，并写入
            bw.write(field.getName()+"="+field.get(obj));
            bw.newLine();
        }
        bw.close();
    }
}

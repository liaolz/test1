package com.llz.demo18;

import java.io.FileInputStream;
import java.io.IOException;
import java.lang.reflect.Constructor;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.Properties;

public class test206 {
    public static void main(String[] args) throws IOException, ClassNotFoundException, NoSuchMethodException, InvocationTargetException, InstantiationException, IllegalAccessException {
        //反射可以和配置文件结合的方式，动态的创建对象，并调用方法

        //1.读取配置文件中的信息
        Properties prop = new Properties();
        FileInputStream fis = new FileInputStream("D:\\idea\\test\\test1\\src\\com\\llz\\test18\\prop.properties");
        prop.load(fis);
        fis.close();

        //2.获取全类名和方法名
        String classname =(String) prop.get("classname");
        String methodName =(String) prop.get("method");

        //3.利用反射创建对象并运行方法
        Class clazz = Class.forName(classname);

        Constructor con = clazz.getDeclaredConstructor();
        Object o = con.newInstance();
        System.out.println(o);

        //获取成员方法并运行
        Method m = clazz.getDeclaredMethod(methodName);
        m.setAccessible(true);
        m.invoke(o);

    }
}

package com.llz.demo14file;

import java.io.File;
import java.io.IOException;

public class test145 {
    public static void main(String[] args) throws IOException {
        //创建，删除

        //createName
        File f1 = new File("D:\\idea\\test\\test2\\c.txt");
        //细节：1.如果当前路径表示的文件是不存在的，则创建成功，返回true
        //       如果当前路径表示的文件是存在的，则创建失败，返回false
        //2.如果父级路径不存在，那么方法会有异常IOException,  D:\\idea\\test\\test2\\ddd
        //3.createNewFile方法创建的一定是文件，如果路径中不包含后缀名，则创建一个没有后缀的文件
        boolean b1 = f1.createNewFile();
        System.out.println(b1);

        //创建文件夹（目录）mkdir
        //细节：1.windows当中路径是唯一的，如果当前路径已经存在，则会创建失败，返回false
        //2.mkdir方法只能创建单级文件夹，无法创建多级文件夹
        File f2 = new File("D:\\idea\\test\\test2\\ddd");
        boolean b2 = f2.mkdir();
        System.out.println(b2);

        //创建多级文件夹   mkdirs
        //细节：既可以创建单级文件夹，也可以创建多级文件夹
        File f3=new File("D:\\idea\\test\\test2\\aaa\\bbb");
        boolean b3 = f3.mkdirs();
        System.out.println(b3);

        //删除
        //细节：如果删的是文件，则直接删除，不走回收站
        //如果删的是空文件夹，则直接删除，不走回收站
        //如果删的是有内容的文件夹，则删除失败
        File f4=new File("D:\\idea\\test\\test2\\a.txt");
        boolean b4 = f4.delete();
        System.out.println(b4);

    }
}

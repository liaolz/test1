package com.llz.demo14file;

import java.io.File;

public class test143 {
    public static void main(String[] args) {
        //File
        //File对象就表示一个路径，可以是文件的路径，也可以是文件夹的路径，这个路径可以存在也可以不存在

        //创建File对象
        String str="D:\\idea\\test\\test2\\llz\\a.txt";
        File f1=new File(str);
        System.out.println(f1);//D:\idea\test\test2\llz\a.txt

        //父级路径：D:\idea\test\test2\llz
        //子级路径：a.txt
        //拼接创建
        String parent="D:\\idea\\test\\test2\\llz";
        String child="a.txt";
        File f2=new File(parent,child);
        System.out.println(f2);//D:\idea\test\test2\llz\a.txt

        //把一个File表示的路径和String表示的路径进行拼接
        File parent2=new File("D:\\idea\\test\\test2\\llz");
        String child2="a.txt";
        File f3=new File(parent2,child2);
        System.out.println(f3);//D:\idea\test\test2\llz\a.txt

    }
}

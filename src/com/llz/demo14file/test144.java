package com.llz.demo14file;

import java.io.File;
import java.text.SimpleDateFormat;

public class test144 {
    public static void main(String[] args) {
        //File的方法

        //1.判断、获取
        //对一个文件的路径进行判断
        File f1=new File("D:\\idea\\test\\test2\\a.txt");
        System.out.println(f1.isDirectory());//false
        System.out.println(f1.isFile());//true
        System.out.println(f1.exists());//true

        //对文件夹路径进行判断
        File f2=new File("D:\\idea\\test\\test2\\bbb");
        System.out.println(f2.isDirectory());//true
        System.out.println(f2.isFile());//false
        System.out.println(f2.exists());//true

        //对一个不存在的路径进行判断
        File f3=new File("D:\\idea\\test\\test2\\c.txt");
        System.out.println(f3.isDirectory());//false
        System.out.println(f3.isFile());//false
        System.out.println(f3.exists());//false

        System.out.println("------------------------");

        //2.length   返回文件的大小（字节数量）
        //细节1：这个方法只能获取文件的大小，单位是字节
        //如果单位要是M G,要除以1024
        //细节2：这个方法无法获取文件夹的大小，如果要获取一个文件夹的大小，需要把这个文件夹里面的所有文件大小都累加起来
        long len = f1.length();
        System.out.println(len);

        //3.获取绝对路径
        String path1 = f1.getAbsolutePath();
        System.out.println(path1);//D:\idea\test\test2\a.txt
        //4.获取路径，定义File时使用的路径
        System.out.println(f2.getPath());
        //5.获取名字
        //细节：文件夹：返回的就是文件夹的名字
        //文件：  a  文件名
        //txt  后缀名、扩展名
        String name1 = f1.getName();
        System.out.println(name1);//a.txt
        String name2 = f2.getName();
        System.out.println(name2);//bbb
        //获取最后修改时间
        long l = f1.lastModified();
        SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
        System.out.println(sdf.format(l));


    }
}

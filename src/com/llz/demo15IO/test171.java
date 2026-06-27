package com.llz.demo15IO;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.util.zip.ZipEntry;
import java.util.zip.ZipOutputStream;

public class test171 {
    public static void main(String[] args) throws Exception {
        //压缩流：把每一个文件/文件夹看成ZipEntry对象放到压缩包

        //先创建一个对象表示要压缩的文件
        File f1=new File("");//文件绝对地址
        //创建一个对象表示压缩的目的地
        File f2=new File("");

        //创建File对象表示压缩包的父级路径
        File f3=new File(f1.getParent());//D\test2
        //创建File对象表示压缩包的路径
        File f4=new File(f3,f1.getName()+".zip");//aaa.zip
        //创建压缩流对象关联压缩包
        ZipOutputStream zos=new ZipOutputStream(new FileOutputStream(f4));
        //获取f1里面的每一个文件，变成ZipEntry对象，放到压缩包中
        toZip(f1,zos,f1.getName());//aaa


    }

    //压缩单个文件
    public static void toZip1(File src, File dest) throws Exception {
        //1.创建压缩流对象
        ZipOutputStream zos=new ZipOutputStream(new FileOutputStream(new File(dest,"a.txt")));
        //2.创建ZipEntry对象，表示压缩包里面的每一个文件和文件夹
        //a.txt就是创建的在压缩包中的地址
        ZipEntry entry=new ZipEntry("a.txt");
        //3.把ZipEntry对象放到压缩包中
        zos.putNextEntry(entry);
        //4.把src里面的数据写到压缩包中
        FileInputStream fis=new FileInputStream(src);
        int b;
        while((b=fis.read())!=-1){
            zos.write(b);
        }
        fis.close();
        zos.closeEntry();
        zos.close();
    }
    public static void toZip(File src, ZipOutputStream zos,String name) throws Exception {
        //进入src文件
        File[] files = src.listFiles();
        //遍历数组
        for (File file : files) {
            //判断是否是文件
            //文件：变成ZipEntry对象压缩   文件夹：递归
            if (file.isFile()) {
                ZipEntry entry = new ZipEntry(name+"\\"+file.getName());//aaa\a.txt
                zos.putNextEntry(entry);
                FileInputStream fis = new FileInputStream(file);
                int b;
                while((b=fis.read())!=-1){
                    zos.write(b);
                }
                fis.close();
                zos.closeEntry();
            }else{
                toZip(file,zos, name+"\\"+file.getName());
            }
        }
    }
}

package com.llz.demo15IO;

import java.io.*;

public class test157 {
    public static void main(String[] args) throws IOException {
        //拷贝一个文件夹，考虑子文件

        //创建对象
        File f1=new File("D:\\idea\\test\\test2\\aaa");
        File f2=new File("D:\\idea\\test\\test2\\bbb");

        //拷贝
        copyDir(f1,f2);


    }
    //拷贝文件
    public static void copyDir(File source, File dest) throws IOException {
        //创建文件夹，即使不存在也不会报错
        dest.mkdirs();

        //递归
        //1.进入文件
        File[] files = source.listFiles();

        //还要对files进行非空判断

        //遍历数组
        for (File file : files) {
            //判断
            if (file.isFile()) {
                //拷贝文件,  文件开始，文件结束
                FileInputStream in = new FileInputStream(file);
                FileOutputStream out = new FileOutputStream(new File(dest, file.getName()));
                int len;
                byte[] bytes=new byte[2];
                while ((len = in.read(bytes)) != -1) {
                    out.write(bytes, 0, len);
                }

                out.close();
                in.close();

            }else{
                //递归
                copyDir(file, new File(dest, file.getName()));
            }
        }
    }
}

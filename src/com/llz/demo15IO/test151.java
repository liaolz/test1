package com.llz.demo15IO;

import java.io.*;

public class test151 {
    public static void main(String[] args) throws IOException {
        //文件拷贝

        //创建对象
        FileInputStream fis = new FileInputStream("D:\\idea\\test\\test2\\a.txt");
        FileOutputStream fos = new FileOutputStream("D:\\idea\\test\\test2\\b.txt");

        //拷贝
        long start=System.currentTimeMillis();
        int b;
        while ((b = fis.read()) != -1) {
            fos.write(b);
        }
        long end=System.currentTimeMillis();
        System.out.println(end-start);

        //释放空间
        //先开的流最后关闭
        fos.close();
        fis.close();

    }
}

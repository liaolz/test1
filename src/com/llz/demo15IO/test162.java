package com.llz.demo15IO;

import java.io.*;

public class test162 {
    public static void main(String[] args) throws IOException {
        //四种方式拷贝文件，并记录时间

        //记录开始时间
        long start = System.currentTimeMillis();

//        method1();
//        method2();
//        method3();
//        method4();

        //记录结束时间
        long end = System.currentTimeMillis();

        System.out.println((end - start)/100.0 +"秒");

    }

    //字节流的基本流：一次写一个
    private static void method1() throws IOException {
        //创建对象
        FileInputStream fis=new FileInputStream("D:\\idea\\test\\test2\\bbb\\aaa.txt");
        FileOutputStream fos=new FileOutputStream("D:\\idea\\test\\test2\\bbb\\bbb.txt");
        //拷贝
        int i;
        while((i=fis.read())!=-1){
            fos.write(i);
        }
        //释放资源
        fos.close();
        fis.close();
    }

    //字节流的基本流，一次输入多个数据
    public static void method2() throws IOException {
        //创建对象
        FileInputStream fis=new FileInputStream("D:\\idea\\test\\test2\\bbb\\aaa.txt");
        FileOutputStream fos=new FileOutputStream("D:\\idea\\test\\test2\\bbb\\bbb.txt");
        //拷贝
        int len;
        byte[] b=new byte[1024];
        while((len=fis.read(b))!=-1){
            fos.write(b,0,len);
        }
        //释放资源
        fos.close();
        fis.close();
    }

    //字节的缓冲流，一次读一个字节
    public static void method3() throws IOException {
        //创建对象
        BufferedInputStream bis=new BufferedInputStream(new FileInputStream("D:\\idea\\test\\test2\\bbb\\aaa.txt"));
        BufferedOutputStream bos=new BufferedOutputStream(new FileOutputStream("D:\\idea\\test\\test2\\bbb\\bbb.txt"));
        //拷贝
        int i;
        while((i=bis.read())!=-1){
            bos.write(i);
        }
        //释放资源
        bis.close();
        bos.close();
    }

    //字节的缓冲流，一次读多个
    public static void method4() throws IOException {
        //创建对象
        BufferedInputStream bis=new BufferedInputStream(new FileInputStream("D:\\idea\\test\\test2\\bbb\\aaa.txt"));
        BufferedOutputStream bos=new BufferedOutputStream(new FileOutputStream("D:\\idea\\test\\test2\\bbb\\bbb.txt"));
        //拷贝
        int len;
        byte[] b=new byte[1024];
        while((len=bis.read(b))!=-1){
            bos.write(b,0,len);
        }
        //释放资源
        bis.close();
        bos.close();
    }
}

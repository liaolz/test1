package com.llz.demo15IO;

import java.io.*;

public class test160 {
    public static void main(String[] args) throws IOException {
        //基本流：FileInputStream FileOutputStream  FileReader  FileWriter
        //高级流：缓冲流、转换流、序列化流、打印流、压缩流

        //缓冲流： BufferedInputStream(字节缓冲输入流)   BufferedOutputStream（字节缓冲输出流）    BufferedReader（字符缓冲输入流）    BufferedWriter（字符缓冲输出流）

        //字节缓冲流：底层自带了长度为8192的缓冲区提高性能，把基本流包装成高级流，本质还是基本流

        //利用字节缓冲流拷贝文件
        //创建对象
        BufferedInputStream bis=new BufferedInputStream(new FileInputStream("D:\\idea\\test\\test2\\bbb\\lll.txt"));
        BufferedOutputStream bos=new BufferedOutputStream(new FileOutputStream("D:\\idea\\test\\test2\\bbb\\ccc.txt"));

        //循环读取
        //会把数据从文件中放到缓冲区中，再由变量b进行运输到输出流的缓冲区再填满后放到文件中
//        int b;
//        while((b=bis.read())!=-1){
//            bos.write(b);
//        }

        //一次读取多个字节
        //与单个一样，但是是由数组bytes运输
        byte[] bytes=new byte[2];
        int len;
        while((len=bis.read(bytes))!=-1){
            bos.write(bytes,0,len);
        }

        //释放资源
        //在底层都对基本流关闭了
        bos.close();
        bis.close();


    }
}

package com.llz.demo15IO;

import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;

public class test149 {
    public static void main(String[] args) throws IOException {
        //IO流:存储和读取数据的解决方案
        //内存读写数据，input output
        //IO流：输入流（读取）  输出流（写出） 按流的方向分
        //IO流：字节流（可以操作所有类型文件）  字符流（只能操作纯文本文件：能直接读懂）   按操作类型分

        //字节流：InputStream(字节输入流)  OutputStream（字节输出流）
        //字符流：Reader（字符输入流）  Writer(字符输出流) 都是抽象类
        //InputStream: FileInputStream        OutputStream:FileOutputStream

        //FileOutputStream:操作本地文件的字节输出流，把程序中的数据写到本地文件中
        //1.创建对象  2.写出数据  3.释放资源

        //写出一段文字到本地文件（非中文）

        //创建对象
        //1.参数是字符串表示的路径或者是File对象都可以
        //2.如果文件不存在会创建一个新的文件夹，但父级路径必须存在
        //3.如果文件已经存在会清空文件
        FileOutputStream fos=new FileOutputStream("D:\\idea\\test\\test2\\a.txt");

        //写出数据
        //write方法的参数是整数，但实际写到本地文件中的是ASCII上对应的字符
        //fos.write(97);
        byte[] bytes1={97,98,99,100,101};
        //fos.write(bytes,1,2);

        //换行写：再次写出一个换行符就可以了
        //windows:\r\n 回车换行
        //Linux:\n
        //Mac:\r
        String str="qwerasdfzxcv";
        byte[] bytes2 = str.getBytes();
        fos.write(bytes2);

        String str3="\r\n";
        fos.write(str3.getBytes());

        String str2="666";
        fos.write(str2.getBytes());
        //续写：如果需要续写，只需要打开续写开关就可以了，在创建对象的第二个参数。 默认为false，关闭续写开关



        //释放资源
        //每次使用完流之后都要释放资源
        fos.close();


    }
}

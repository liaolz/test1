package com.llz.demo15IO;

import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.IOException;

public class test155 {
    public static void main(String[] args) throws IOException {
        //字符流：字节流+字符集  操作纯文本文件
        //输入流：一次读一个文件，遇到中文，一次读多个字节
        //输出流：底层会把数据按照指定的编码方式进行编码，变成字节再写到文件中

        //Reader:FileReader:操作本地文件的字符输入流
        //Writer:FileWriter；操作本地文件的字符输出流


        //FileReader

        //创建对象
        //如果文件不存在，就直接报错
        FileReader fr=new FileReader("D:\\idea\\test\\test2\\c.txt");

        //读取数据

        char[] chars=new char[2];
        int len;
        //有参的：把读取数据、解码、强制转换三步合并了，把强转之后的字符放到数组当中
        while((len=fr.read(chars))!=-1){
            //把数组中的数据变成字符串再打印
            System.out.print(new String(chars,0,len));
        }

        //空参的：按字节读取，遇到中文，一次读多个字节，读取后解码，返回整数
        //在读取之后，方法的底层还会进行解码并转成十进制，把十进制作为返回值，表示在字符集上的数字
        //英文、中文：文件里面二进制数据读取，解码转成十进制
//        int ch;
//        while((ch=fr.read())!=-1){
//            System.out.print((char)ch);
//        }

        //释放资源
        fr.close();


    }
}

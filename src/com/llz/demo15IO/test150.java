package com.llz.demo15IO;

import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;

public class test150 {
    public static void main(String[] args) throws IOException {
        //FileInputStream：操作本地文件的字节输出流，把本地文件中的数据读取到程序中
        //1.创建字节输入流对象   2.读数据  3.释放资源

        //1.创建对象
        //如果文件不存在直接报错，数据不存在，没必要创建
        FileInputStream fis = new FileInputStream("D:\\idea\\test\\test2\\a.txt");

        //2.读取数据
        //read:当读不到数据时返回-1，  读取的数据是在Ascii上对应的数字，  空格也是数据,   读取一次数据就会移动一次
        //int b1 = fis.read();
        //System.out.println(b1);
        //int b2 = fis.read();
        //System.out.println((char)b2);

        //循环读取
        int b3;
        while ((b3 = fis.read()) != -1) {
            System.out.print((char) b3);
        }


        //3.释放资源
        fis.close();


    }
}

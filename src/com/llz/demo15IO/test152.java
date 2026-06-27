package com.llz.demo15IO;

import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;

public class test152 {
    public static void main(String[] args) throws IOException {
        //拷贝大的文件
        //一次读取一个字节数组的数据，每次读取都会尽可能把数组装满   1024的整数倍，1024*1024*5，5mb

        //创建对象
        FileInputStream fis=new FileInputStream("D:\\idea\\test\\test2\\a.txt");
        //FileOutputStream fos=new FileOutputStream("D:\\idea\\test\\test2\\b.txt");
        FileInputStream fis2=new FileInputStream("D:\\idea\\test\\test2\\b.txt");


        //读取数据
        byte[] b=new byte[2];
        //一次读取多个字节数据，具体读多少，跟数组长度有关
        //返回值：本次读取多少个字节的数据
        int len = fis.read(b);
        System.out.println(len);//2
        String str=new String(b);
        System.out.println(str);
        //一次读取读取多个数据：
        //每次读取都会把原来数组中的元素覆盖，但是当读取的数据个数不足数组长度时，不会全部覆盖，并且返回值是数据的长度而不是数组的长度，读不到数据时会返回-1，并且数组还是上一次的数据
       byte[] b2=new byte[2];
       int len2 = fis2.read(b2);
       System.out.println(len2);
       String str2=new String(b2,0,len2);
       System.out.println(str2);

       int len3 = fis2.read(b2);
       System.out.println(len3);
       String str3=new String(b2,0,len3);
       System.out.println(str3);

       int len4 = fis2.read(b2);
       System.out.println(len4);
       String str4=new String(b2,0,len4);
       System.out.println(str4);



        //释放资源
        fis2.close();
        //fos.close();
        fis.close();


    }
}

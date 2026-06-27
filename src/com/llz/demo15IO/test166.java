package com.llz.demo15IO;

import java.io.*;

public class test166 {
    public static void main(String[] args) throws IOException {
        //利用字节流读取数据，每次读一行，不能有乱码

        //创建对象
        //先创建字节流，再用转换流把字节流转成字符流，再用字符缓冲流读取
//        FileInputStream fis =new FileInputStream("D:\\idea\\test\\test2\\bbb\\aaa.txt");
//        InputStreamReader isr = new InputStreamReader(fis);
//        BufferedReader br = new BufferedReader(isr);
        BufferedReader br = new BufferedReader(new InputStreamReader(new FileInputStream("D:\\idea\\test\\test2\\bbb\\aaa.txt")));
        //读取数据
        String s;
        while((s=br.readLine())!=null){
            System.out.println(s);
        }
        //释放资源
        br.close();
//        isr.close();
//        fis.close();


    }
}

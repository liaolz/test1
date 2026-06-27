package com.llz.demo15IO;

import java.io.*;
import java.nio.charset.Charset;

public class test165 {
    public static void main(String[] args) throws IOException {
        //高级流：转换流，是字符流
        //InputStreamReader (转换输入流)   OutputStreamWriter (转换输出流)
        //是字符流和字节流的桥梁

        //利用转换流按照指定字符编码读取

//        //创建对象
//        InputStreamReader isr = new InputStreamReader(new FileInputStream("D:\\idea\\test\\test2\\bbb\\gbkfile.txt"),"GBK");
//        //读取数据
//        int c;
//        while((c= isr.read())!=-1){
//            System.out.print((char)c);
//        }
//        //释放资源
//        isr.close();

        //替代方案
        FileReader fr = new FileReader("D:\\idea\\test\\test2\\bbb\\gbkfile.txt", Charset.forName("GBK"));
        int c;
        while ((c = fr.read()) != -1) {
            System.out.print((char) c);
        }
        //释放资源
        fr.close();


        //利用转换流按照指定字符编码写出

//        OutputStreamWriter osw = new OutputStreamWriter(new FileOutputStream(""),"GBK");
//        osw.write("你好");
//        osw.close();

        //替代方案
        FileWriter fw = new FileWriter("", Charset.forName("GBK"));
        fw.write("你好");
        fw.close();

        //将本地文件的GBK转成UTF-8

//        InputStreamReader isr = new InputStreamReader(new FileInputStream(""), "GBK");
//        OutputStreamWriter osw = new OutputStreamWriter(new FileOutputStream(""), "UTF-8");
//        //读取数据
//        int c2;
//        while ((c2 = isr.read()) != -1) {
//            osw.write((char) c2);
//        }
//        osw.close();
//        isr.close();

        //替代方案
        FileReader fr2=new FileReader("", Charset.forName("GBK"));
        FileWriter fw2=new FileWriter("", Charset.forName("UTF-8"));
        int c3;
        while ((c3 = fr2.read()) != -1) {
            fw2.write((char) c3);
        }
        fw2.close();
        fr2.close();


    }
}

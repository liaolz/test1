package com.llz.demo15IO;

import java.io.*;

public class test161 {
    public static void main(String[] args) throws IOException {
        //字节缓冲流：底层与字节基本流一样，有缓冲区，也是把基本流变成高级流
        //8192个长度，字符，2个字节，16kb

        //创建对象
        BufferedReader br=new BufferedReader(new FileReader("D:\\idea\\test\\test2\\bbb\\lll.txt"));
        BufferedWriter bw=new BufferedWriter(new FileWriter("D:\\idea\\test\\test2\\bbb\\mmm.txt"));

        //读取数据
        //readLine方法在读取的时候，一次读一整行，直到回车换行结束
        //但是不会吧回车换行读到内存中

//        String line1 = br.readLine();
//        System.out.println(line1);

        //写出数据
        bw.write("qwer");
        //跨平台的换行，在任何操作系统都可以换行
        bw.newLine();

        String line;
        while((line=br.readLine())!=null){
            System.out.println(line);
        }

        //释放资源
        bw.close();
        br.close();

    }
}

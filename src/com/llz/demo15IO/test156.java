package com.llz.demo15IO;

import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;

public class test156 {
    public static void main(String[] args) throws IOException {
        //FileWriter

        //创建对象
        //如果文件不存在会创建一个新的文件，但是要保证父级路径存在
        //如果文件已经存在，会清空文件，不想清空可以打开续写开关
        FileWriter fw=new FileWriter("D:\\idea\\test\\test2\\aaa\\lll.txt");

        //写入数据
        //如果writer方法的参数是整数，那么写在文件中的是整数在字符集上对应的字符
        //fw.write(25105);//会根据字符集进行编码，把编码后的写入

        //fw.write("阿斯蒂芬");

        //fw.flush();
        //下面还可以继续写数据

        char[] chars={'a','d','g','我'};
        fw.write(chars);

        //释放资源
        fw.close();


    }
}

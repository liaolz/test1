package com.llz.demo15IO;

import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;

public class test158 {
    public static void main(String[] args) throws IOException {
        //文件加密：将原始文件中的每一个字节数据更改并保存，读取加密的文件并反向解密
        //^：异或    两边为数字时，会先转成二进制，再在每一位进行异或，结果再转成十进制
        //一个数字异或两次相同数字之后就是本身

        //创建对象,关联原始文件
        FileInputStream fis=new FileInputStream("");
        //创建对象，关联加密文件
        FileOutputStream fos=new FileOutputStream("");

        //加密
        int b;
        while((b=fis.read())!=-1){
            fos.write(b^9);
        }
        //解密的时候，只需要把创建对象时的文件路径修改

        //释放资源
        fos.close();
        fis.close();


    }
}

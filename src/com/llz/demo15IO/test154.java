package com.llz.demo15IO;

import java.io.UnsupportedEncodingException;
import java.util.Arrays;

public class test154 {
    public static void main(String[] args) throws UnsupportedEncodingException {
        //字符集：ASCII、 GBK、 Unicode
        //字节流读取中文会有乱码

        //ASCII字符集：存储英文只需要一个字节,  在前面补0，补齐8位

        //GBK字符集:英文也是一个字节，二进制前面补0，完全兼容ASCII，
        // 汉字：一个汉字用两个字节存储，第一个字节：高位字节  第二个字节：低位字节
        //高位字节二进制一定以1开头，转成十进制是负数，用来区分中文和英文

        //Unicode:英文字节前面补0，一个字节
        //中文：三个字节，第一个字节前面补1110 ，第二个字节前面补10， 第三个字节前面补10，其他比特就用对应的数字填补

        //乱码：1.读取数据时未读完整个汉字
        //2.编码和解码时的方式不统一
        //不要用字节流读取文本文件，  编码和解码时使用同一个码表，同一个编码方式
        //字节流拷贝不会出现乱码


        //编码
        String str="ai立刻就会";
        byte[] bytes1 = str.getBytes();
        System.out.println(Arrays.toString(bytes1));//[97, 105, -25, -85, -117, -27, -120, -69, -27, -80, -79, -28, -68, -102]

        byte[] bytes2 = str.getBytes("GBK");
        System.out.println(Arrays.toString(bytes2));//[97, 105, -63, -94, -65, -52, -66, -51, -69, -31]

        //解码
        String str2=new String(bytes1);
        System.out.println(str2);
        String str3=new String(bytes2,"GBK");
        System.out.println(str3);

    }
}

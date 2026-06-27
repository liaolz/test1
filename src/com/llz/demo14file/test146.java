package com.llz.demo14file;

import java.io.File;

public class test146 {
    public static void main(String[] args) {
        //File的成员方法

        //获取、遍历
        File f1=new File("D:\\idea\\test\\test2\\aaa");
        //listFiles方法
        //细节：1.当调用者File表示的路径不存在时，返回null
        //2.当调用者File表示的路径是文件时，返回null
        //3.当调用者File表示的路径是一个空文件夹时，返回一个长度为0的数组
        //4.当调用者File表示的路径是一个有内容的文件夹时，将里面所有的文件和文件夹的路径放在File数组中返回
        //5.当调用者File表示的路径是一个有隐藏文件的文件夹时，将里面所有的文件和文件夹的路径放在File类型数组中返回，包括隐藏文件
        //6.当调用者File表示的路径是需要权限才能访问时，返回null
        //获取文件夹里面所有的内容，把所有内容放到数组中返回
        File[] files = f1.listFiles();
        for (File file : files) {
            //files依次表示aaa文件夹里面的每一个文件或者文件夹
            System.out.println(file);
        }

        System.out.println("------");

        //获取并遍历
        File f2=new File("D:\\idea\\test\\test2\\aaa");
        //需求：打印所有的txt文件
        File[] arr = f2.listFiles();
        for (File file : arr) {
            //file 依次表示aaa文件夹里面的每一个文件或者文件夹的路径
            if(file.isFile()&&file.getName().endsWith(".txt")){
                System.out.println(file);
            }
        }

    }
}

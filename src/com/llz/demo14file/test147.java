package com.llz.demo14file;

import java.io.File;
import java.io.IOException;

public class test147 {
    public static void main(String[] args) throws IOException {
        //在当前模块下的aaa文件中创建一个a.txt文件
        File f1=new File("D:\\idea\\test\\test2\\a.txt");
        boolean b1 = f1.createNewFile();
        System.out.println(b1);

        //定义一个方法，找某一个文件夹是否有以avi结尾的电影（不考虑子文件夹）
        File f2=new File("D:\\idea\\test\\test2");
        boolean b2 = haveAVI(f2);
        System.out.println(b2);

        //找到所有以avi结尾的电影，需要考虑子文件夹
        //递归思想
        //1.进入文件夹
        //2.遍历数组
        //3.判断
        //4.判断
        File f3=new File("D:\\idea\\test\\test2");
        findAVI(f3);


    }

    public static void findAVI(){
        //获取所有盘符
        File[] arr = File.listRoots();
        for (File file : arr) {
            findAVI(file);
        }
    }

    public static void findAVI(File f){
        //1.进入文件夹
        File[] files = f.listFiles();
        //2.遍历数组
        //可能有文件夹需要权限，会返回null
        if(files!=null){
            for(File file:files){
                //3.判断
                if(file.isFile()){
                    if(file.getName().endsWith(".avi")){
                        System.out.println(file);
                    }
                }else{
                    //4.判断
                    //如果是文件夹就可以进行递归
                    //再次调用本方法的时候，参数是次一级路径
                    findAVI(file);
                }
            }
        }
    }

    //作用：用来找某一个文件夹中是否存在以avi结尾的文件
    public static boolean haveAVI(File file){
        File[] files = file.listFiles();
        for (File f : files) {
           if(f.isFile()&&f.getName().endsWith(".avi")){
               return true;
           }
        }
        return false;
    }
}

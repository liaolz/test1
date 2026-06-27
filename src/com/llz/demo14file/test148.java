package com.llz.demo14file;

import java.io.File;
import java.util.HashMap;
import java.util.Map;
import java.util.Set;

public class test148 {
    public static void main(String[] args) {
        //删除一个多级文件夹
        File f1=new File("D:\\idea\\test\\test2\\aaa");
        //delete(f1);


        //统计一个文件夹的总大小
        //getLen(f1);


        //统计一个文件夹中每种文件夹的个数并打印
        File f2=new File("D:\\idea\\test\\test2\\aaa");
        HashMap<String, Integer> hm = getCount(f2);
        System.out.println(hm);


    }

    //统计一个文件夹中每种文件的个数
    //返回值： 用来统计的map集合
    //    键：后缀名   值：次数
    public static HashMap<String,Integer> getCount(File f){
        //1.先定义集合用来统计
        HashMap<String,Integer> hm=new HashMap<String,Integer>();
        //2.统计
        File[] files = f.listFiles();
        for (File file : files) {
            if(file.isFile()){
                String[] arr = file.getName().split("\\.");
                if(arr.length>=2){
                    String endName=arr[arr.length-1];
                    if(hm.containsKey(endName)){
                        //存在
                        hm.put(endName,hm.get(endName)+1);
                    }else{
                        //不存在
                        hm.put(endName,1);
                    }
                }
            }else{
                //如果是文件夹
                HashMap<String, Integer> sonMap = getCount(file);
                //遍历集合，添加
                Set<Map.Entry<String, Integer>> entries = sonMap.entrySet();
                for (Map.Entry<String, Integer> entry : entries) {
                    String key = entry.getKey();
                    int value = entry.getValue();
                    //判断在map集合中是否包含entry中的键值对，并添加
                    if(hm.containsKey(key)){
                        hm.put(key,hm.get(key)+value);
                    }else{
                        hm.put(key,value);
                    }
                }
            }
        }
        return hm;
    }

    //用来统计一个文件夹的总大小
    //所有文件的大小
    public static long getLen(File f){
        long len=0;
        File[] files = f.listFiles();
        //遍历
        for (File file : files) {
            if (file.isFile()) {
                len+=file.length();
            }else{
                //如果是文件夹，就递归
                len+=getLen(file);
            }
        }
        return len;
    }

    //删除文件夹
    public static void delete(File f) {
        //1.进入文件夹
        //2.遍历数组
        //3.判断
        //4.判断
        File[] files = f.listFiles();
        for (File file : files) {
            if(file.isFile()){
                file.delete();
            }else{
                //文件夹，就递归
                delete(file);
            }
        }
        f.delete();
    }
}

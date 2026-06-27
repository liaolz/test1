package com.llz.demo15IO;

import java.io.*;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.stream.Stream;

public class test159 {
    public static void main(String[] args) throws IOException {
        //修改文件中的数据
        //本来数据是：2-1-9-4-7-8
        //将文件中数据排序

        //细节：文件不要有空格   文件不要有bom头

        //先创建对象
        FileReader fr = new FileReader("D:\\idea\\test\\test2\\bbb\\lll.txt");


        //读出数据
        int b;
        StringBuilder sb = new StringBuilder();
        while ((b = fr.read()) != -1) {
            sb.append((char) b);
        }
        String str = sb.toString();

        fr.close();

        //将数据排序
//        String[] arr = str.split("-");
//        ArrayList<Integer> list = new ArrayList<>();
//        for (int i = 0; i < arr.length; i++) {
//            list.add(Integer.parseInt(arr[i]));
//        }
//        Collections.sort(list);
        Integer[] arr = Arrays.stream(sb.toString().split("-")).map(Integer::parseInt).sorted().toArray(Integer[]::new);


        //写出数据
        FileWriter fw=new FileWriter("D:\\idea\\test\\test2\\bbb\\zzz.txt");
//        for (int i = 0; i < list.size(); i++) {
//            if (i == list.size() - 1) {
//                fw.write(list.get(i)+"");
//            }else{
//                fw.write(list.get(i)+"-");
//            }
//        }

        String s = Arrays.toString(arr).replace(", ", "-");
        s.substring(1, s.length()-1);
        fw.write(s);

        //释放资源
        fw.close();


    }
}

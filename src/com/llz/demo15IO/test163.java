package com.llz.demo15IO;

import java.io.*;
import java.util.*;

public class test163 {
    public static void main(String[] args) throws IOException {
        //修复出师表，并保存到新文件中

        //读取数据
        BufferedReader br = new BufferedReader(new FileReader("D:\\idea\\test\\test2\\bbb\\csb.txt"));
        String line;
        ArrayList<String> list = new ArrayList<String>();
        TreeMap<Integer, String> tm = new TreeMap<>();
        while((line=br.readLine())!=null){
            list.add(line);
            //序号：键
            //内容：值
            //直接添加，自动排序，根据键
            tm.put(Integer.parseInt(line.split("\\.")[0]), line.split("\\.")[1]);
        }
        br.close();

        /*  第一种写法，用ArrayList
        //排序
        Collections.sort(list,new Comparator<String>() {
            @Override
            public int compare(String o1, String o2) {
//                String[] split1 = o1.split("\\.");
//                String[] split2 = o2.split("\\.");
//                return split1[0].compareTo(split2[0]);
                int i1 = Integer.parseInt(o1.split("\\.")[0]);
                int i2 = Integer.parseInt(o2.split("\\.")[0]);
                return i1 - i2;
            }
        });

        //把排序的结果写出
        BufferedWriter bw=new BufferedWriter(new FileWriter("D:\\idea\\test\\test2\\bbb\\bbb.txt"));
        for (String s : list) {
            bw.write(s);
            bw.newLine();
        }
        bw.close();
        */


        //第二种写法
        BufferedWriter bw=new BufferedWriter(new FileWriter("D:\\idea\\test\\test2\\bbb\\bbb.txt"));
        Set<Map.Entry<Integer, String>> entries = tm.entrySet();
        for (Map.Entry<Integer, String> entry : entries) {
            //把值写进文件中
            bw.write(entry.getValue());
            bw.newLine();
        }
        bw.close();

    }
}

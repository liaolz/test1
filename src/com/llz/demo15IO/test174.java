package com.llz.demo15IO;

import java.io.*;
import java.util.ArrayList;
import java.util.Collections;

public class test174 {
    public static void main(String[] args) throws IOException {
        //随机点名器
        //有一个文件里面存储了班级同学的信息，每一个信息占一行，格式为：张三-男-23，要求随机点名，只显示名字

        //1.先获取学生信息
        BufferedReader br = new BufferedReader(new FileReader(""));
        ArrayList<String> list = new ArrayList<>();
        String str;
        while ((str = br.readLine()) != null) {
            list.add(str);
        }
        br.close();

        //2.随机抽取数据，并处理打印
        Collections.shuffle(list);
        String s = list.get(0);
        String result = s.split("-")[0];
        System.out.println(result);


    }
}

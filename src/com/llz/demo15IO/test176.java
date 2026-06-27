package com.llz.demo15IO;

import java.io.*;
import java.util.ArrayList;
import java.util.Collections;

public class test176 {
    public static void main(String[] args) throws IOException {
        //一个文件里面存储了班级同学的信息，每一个信息占一行，格式为：张三-男-23，要求随机点名,第三次一定是张三

        //1.先把数据获取出来
        ArrayList<String> list = new ArrayList<>();
        BufferedReader br=new BufferedReader(new FileReader(""));
        String str;
        while((str=br.readLine())!=null){
            list.add(str);
        }
        br.close();

        //2.把运行次数存到文件中，因此获取运行次数
        BufferedReader br2=new BufferedReader(new FileReader(""));
        String str2=br2.readLine();
        int count=Integer.parseInt(str2);
        br2.close();
        count++;//表示程序第几次运行

        //3.判断，是否打印张三
        if(count==3){
            //System.out.println("张三");
        }else{
            Collections.shuffle(list);
            String s = list.get(0);
            //System.out.println(s);
        }

        //4.再把新的运行次数添加会文件
        BufferedWriter bw=new BufferedWriter(new FileWriter(""));
        bw.write(count+"");
        bw.close();


    }
}

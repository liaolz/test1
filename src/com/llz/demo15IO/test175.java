package com.llz.demo15IO;

import java.io.*;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Random;

public class test175 {
    public static void main(String[] args) throws IOException {
        //一个文件里面存储了班级同学的信息，每一个信息占一行，格式为：张三-男-23，要求随机点名
        //70%的概率男生，30%的概率女生  随机生成100万次，看是否接近7：3

        //1.先把数据获取出来,并分到两个集合中
        ArrayList<String> boyNameList = new ArrayList<>();
        ArrayList<String> girlNameList = new ArrayList<>();
        BufferedReader br = new BufferedReader(new FileReader(""));
        String str;
        while((str= br.readLine())!=null){
            String[] arr = str.split("-");
            if("男".equals(arr[1])){
                //抽取到集合中的是姓名
                boyNameList.add(arr[0]);
            }else{
                girlNameList.add(arr[0]);
            }
        }
        br.close();

        //2.定义集合用来表示权重
        ArrayList<Integer> list=new ArrayList<>();
        Collections.addAll(list,1,1,1,1,1,1,1,0,0,0);

        //3.定义变量，用来表示男生和女生的次数
        int boyCount=0;
        int girlCount=0;

        //4.循环抽取
        Random r=new Random();
        for (int i = 0; i < 100; i++) {
            int index=r.nextInt(boyNameList.size());
            int weight=list.get(index);
            if(weight==1){
                Collections.shuffle(boyNameList);
                String boyInfo=boyNameList.get(0);
                //System.out.println(boyInfo);
                boyCount++;
            }else if(weight==0){
                    Collections.shuffle(girlNameList);
                    String girlInfo=girlNameList.get(0);
                    //System.out.println(girlInfo);
                    girlCount++;
            }
        }

        //5.把随机次数打印
       // System.out.println(boyCount);
       // System.out.println(girlCount);


    }
}

package com.llz.demo15IO;

import java.io.*;
import java.util.ArrayList;
import java.util.Collections;

public class test177 {
    public static void main(String[] args) throws IOException {
        //一个文件里面存储了班级同学的信息，每一个姓名占一行，要求随机点名
        //要求：被点到的不会再别点到，所有同学都被点过了就开启下一轮

        //1.先定义字符串表示初始数据路径
        String src="";

        //2.定义字符串表示备份数据路径
        String backups="";

        //3.获取初始文件中的数据，每次进行一次后，都重新获取数据，因此只需要对文件进行删除的操作
        ArrayList<String> list=readFile(src);

        //4.对初始数据进行判断，看是否为空
        if(list.size()==0){
            //为空，表示已经进行过一轮了，需要开启下一轮
            //1.先把数据读出来
            list=readFile(backups);
            //2.再把数据写道初始路径中
            writeFile(src,list,false);
            //3.再把备份文件删除
            new File(backups).delete();
        }
        //此时，不管是否进行了一轮，文件中的数据都不会为0,进行随机点名
        Collections.shuffle(list);
        String result = list.get(0);
        System.out.println(result);
        String remove = list.remove(0);
        //再把删除玩的集合，放到初始文件中
        writeFile(src,list,false);
        //再把删除学生姓名存到备份文件中,续写
        writeFile(backups,remove,true);


    }

    //根据传入的地址，玩文件中添加一个字符串，并可以决定是否续写
    private static void writeFile(String pathFile, String str, boolean append) throws IOException {
        BufferedWriter bw=new BufferedWriter(new FileWriter(pathFile,append));
        bw.write(str);
        bw.newLine();
        bw.close();
    }

    //根据传入的集合，往文件中添加数据，并且可以决定是否续写
    private static void writeFile(String pathFile, ArrayList<String> list, boolean append) throws IOException {
        BufferedWriter bw = new BufferedWriter(new FileWriter(pathFile, append));
        for (String s : list) {
            bw.write(s);
            bw.newLine();
        }
        bw.close();
    }

    //根据传入的字符串路径读取数据
    private static ArrayList<String> readFile(String pathFile) throws IOException {
        BufferedReader br=new BufferedReader(new FileReader(pathFile));
        ArrayList<String> list=new ArrayList<>();
        String s;
        while((s= br.readLine())!=null){
            list.add(s);
        }
        br.close();
        return list;
    }
}

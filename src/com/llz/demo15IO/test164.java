package com.llz.demo15IO;

import java.io.*;

public class test164 {
    public static void main(String[] args) throws IOException {
        //实现一个验证程序运行次数的小程序，当程序运行超过三次时给出提示：本软件只能免费使用三次，欢迎你注册会员后继续使用
        //第一次运行控制台输出，欢迎使用本软件，第一次使用免费~
        //统计次数：把数字保存到文件中

        //先把文件中的数字读取到内存中
        BufferedReader br = new BufferedReader(new FileReader("D:\\idea\\test\\test1\\src\\com\\llz\\demo15IO\\count.txt"));
        String str = br.readLine();
        br.close();
        int count = Integer.parseInt(str);
        count++;

        //进行判断
        if(count<4){
            System.out.println("欢迎使用本软件，第"+count+"次使用免费~");
        }else{
            System.out.println("本软件只能免费使用三次，欢迎你注册会员后继续使用");
        }

        //把次数增加后，并写进去
        BufferedWriter bw = new BufferedWriter(new FileWriter("D:\\idea\\test\\test1\\src\\com\\llz\\demo15IO\\count.txt"));
        bw.write(String.valueOf(count));
        bw.close();

        //细节：在创建io流的时候，随用随创建，什么时候不用什么时候关闭
        //在创建输出流的时候，会把文件清空

    }
}

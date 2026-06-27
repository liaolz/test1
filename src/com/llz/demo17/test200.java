package com.llz.demo17;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.net.ServerSocket;
import java.net.Socket;

public class test200 {
    public static void main(String[] args) throws IOException {
        //利用BS架构，接收浏览器的消息并打印
        //客户端不需要写
        //服务器接受数据并打印

        //创建对象
        ServerSocket ss=new ServerSocket(10000);

        //等待客户链接
        Socket socket = ss.accept();

        //读取数据
        //BufferedReader br=new BufferedReader(new InputStreamReader(socket.getInputStream()));
        InputStreamReader isr=new InputStreamReader(socket.getInputStream());
        int b;
        while((b=isr.read())!=-1){
            System.out.print((char)b);
        }

        socket.close();
        ss.close();

    }
}

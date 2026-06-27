package com.llz.demo17;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.net.ServerSocket;
import java.net.Socket;

public class test195_2 {
    public static void main(String[] args) throws IOException {
        //创建对象
        ServerSocket ss=new ServerSocket(10000);

        //等待客户链接
        Socket socket = ss.accept();

        //读取数据
        BufferedReader br=new BufferedReader(new InputStreamReader(socket.getInputStream()));
        int b;
        while((b=br.read())!=-1){
            System.out.print((char)b);
        }

        socket.close();
        ss.close();

    }
}

package com.llz.demo17;

import java.io.*;
import java.net.ServerSocket;
import java.net.Socket;
import java.util.UUID;
import java.util.logging.SocketHandler;

public class test198_2 {
    public static void main(String[] args) throws IOException {
        //1.创建对象
        ServerSocket ss = new ServerSocket(10000);


        while (true) {
            //2.等待客户端连接
            Socket socket = ss.accept();

           //开启一条线程
            //一个用户就对应服务端的一条线程
            new Thread(new MyRunnable(socket)).start();
        }


    }
}

package com.llz.demo17;

import java.io.IOException;
import java.io.OutputStream;
import java.net.DatagramSocket;
import java.net.Socket;
import java.net.SocketException;
import java.util.Scanner;

public class test195 {
    public static void main(String[] args) throws IOException {
        //多发多收：客户端多次发送数据，服务器多次接收数据，并打印

        //创建对象
        Socket socket = new Socket("192.168.137.1", 10000);

        //写出数据
        OutputStream os = socket.getOutputStream();
        Scanner sc = new Scanner(System.in);
        while (true) {
            System.out.println("请输入你要发送的信息：");
            String str = sc.nextLine();
            if("886".equals(str)){
                break;
            }
            os.write(str.getBytes());
        }

        socket.close();


    }
}

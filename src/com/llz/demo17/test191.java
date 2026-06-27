package com.llz.demo17;

import java.io.IOException;
import java.net.*;
import java.util.Scanner;

public class test191 {
    public static void main(String[] args) throws IOException {
        //UDP发送数据：数据来自于键盘录入，直到输入886，发送数据结束
        //UDP接收数据：因为不知道发送端什么时候停止发送，采用死循环

        //同时当允许发送端运行多个时，就是一个聊天室

        //创建对象
        DatagramSocket ds=new DatagramSocket();

        Scanner sc=new Scanner(System.in);
        while (true) {
            //打包数据
            System.out.println("请输入要发送的文字：");
            String str=sc.nextLine();
            if("886".equals(str)){
                break;
            }
            byte[] bytes = str.getBytes();
            InetAddress address = InetAddress.getByName("yi");
            int port = 10086;
            DatagramPacket dp = new DatagramPacket(bytes, bytes.length, address, port);

            //发送数据
            ds.send(dp);

        }

        //释放资源
        ds.close();

    }
}

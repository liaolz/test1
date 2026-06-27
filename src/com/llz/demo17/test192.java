package com.llz.demo17;

import java.io.IOException;
import java.net.DatagramPacket;
import java.net.DatagramSocket;
import java.net.InetAddress;
import java.net.SocketException;

public class test192 {
    public static void main(String[] args) throws IOException {
        //创建对象
        DatagramSocket ds=new DatagramSocket(10086);

        //接收数据
        byte[] bytes=new byte[1024];
        DatagramPacket dp=new DatagramPacket(bytes,bytes.length);

        while (true) {
            ds.receive(dp);

            //解析数据
            byte[] data = dp.getData();
            int len = dp.getLength();
            String name = dp.getAddress().getHostName();
            String ip = dp.getAddress().getHostAddress();
            System.out.println("ip为"+ip+",主机为"+name+"的人,发送了数据"+new String(data,0,len));
        }


        //释放资源


    }
}

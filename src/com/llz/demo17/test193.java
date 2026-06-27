package com.llz.demo17;

import java.io.IOException;
import java.net.DatagramPacket;
import java.net.InetAddress;
import java.net.MulticastSocket;

public class test193 {
    public static void main(String[] args) throws IOException {
        //UDP的三种通信方式：单播、组播、广播

        //1.单播：一对一

        //2.组播：一对一组
        //组播地址：224.0.0.0~239.255.255.255，其中224.0.0.0~224.0.0.255是预留的组播地址
        //创建发送端代码
        MulticastSocket ms=new MulticastSocket();

        //创建DatagramPacket对象
        String s="你好";
        byte[] bytes = s.getBytes();
        InetAddress address = InetAddress.getByName("224.0.0.1");
        int port=10000;
        DatagramPacket packet=new DatagramPacket(bytes,bytes.length,address,port);

        ms.send(packet);

        ms.close();

        //接收端
//        MulticastSocket ms2=new MulticastSocket(10000);
//
//        //将本机添加到224.0.0.1的这一组
//        InetAddress address2 = InetAddress.getByName("224.0.0.1");
//        ms2.joinGroup(address2);
//
//        byte[] buf=new byte[1024];
//        DatagramPacket packet2=new DatagramPacket(buf,buf.length);
//        ms2.receive(packet2);
//
//        //解析数据
//        byte[] data = packet2.getData();
//        int len = packet2.getLength();
//        String name = packet2.getAddress().getHostName();
//        String ip = packet2.getAddress().getHostAddress();
//        System.out.println("ip为"+ip+",主机为"+name+"的人,发送了数据"+new String(data,0,len));
//
//        ms2.close();

        //3.广播：一对多
        //广播地址：255.255.255.255
        //只需要在单播的基础上，把ip改为255.255.255.255即可

    }
}

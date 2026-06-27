package com.llz.demo17;

import java.io.IOException;
import java.net.DatagramPacket;
import java.net.DatagramSocket;
import java.net.InetAddress;
import java.net.SocketException;

public class test190 {
    public static void main(String[] args) throws IOException {
        //UDP接收数据：1.创建接收端的DatagramSocket对象
        //2.接受打包好的数据
        //3.解析数据包
        //4.释放资源

        //创建对象，在接收的时候，一定要绑定端口，并且要和发送端的端口保持一致
        DatagramSocket ds=new DatagramSocket(10086);

        //接收数据
        byte[] bytes=new byte[1024];
        DatagramPacket dp=new DatagramPacket(bytes,bytes.length);

        //该方法是阻塞的
        //程序执行到这一步时，会在这里等待，等发送端发送数据
        ds.receive(dp);

        //解析数据
        byte[] data = dp.getData();
        int len = dp.getLength();
        InetAddress address = dp.getAddress();
        int port = dp.getPort();
        System.out.println("接收到数据"+new String(data,0,len));
        System.out.println("该数据是从"+address+"这台电脑的"+port+"这个端口发出的");

        //释放资源
        ds.close();

        //注意：要先运行接收端，在运行发送端


    }
}

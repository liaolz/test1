package com.llz.demo17;

import java.io.IOException;
import java.net.*;

public class test189 {
    public static void main(String[] args) throws IOException {
        //网络编程：在网络通信协议下，不同计算机上运行的程序，进行数据的传输
        //计算机跟计算机通过网络进行数据传输，通过Java.net包下的方法

        //常见的软件架构：CS  BS
        //CS:需要下载客户端，客户端/服务器
        //BS：通过浏览器，网址访问  浏览器/服务端
        //BS:不需要开发客户端，只需要页面+服务端   用户不需要下载，但是画质等差
        //CS:画质等好，需要开发客户端+服务端， 用户下载麻烦  设用于游戏

        //网络编程三要素：
        //IP:设备在网络中的地址，是唯一的标识
        //端口号：应用程序在设备中唯一的标识
        //协议：数据在网络中传输的规则，UDP,TCP,http,https,ftp

        //IP：IPv4,IPv6
        //IPv4:32位，分成4组，用逗号隔开，没有负数，0~255
        //IPv6：Ipv4数量有限，采用128位地址长度，分成8组，一组16个比特，冒分十六进制，冒号分割，16进制
        //IPv4:公网地址（万维网使用）和私有地址（局域网使用）
        //192，168开头就是私有地址，专门为组织机构内部使用，以此节省Ip
        //127，0，0，1：也可以是localhost，是回送网址也称本地回环网址，本机ip，永远只会寻找当前所在本机
        //ipconfig:查看本机IP地址
        //ping:检查网络是否连通

        //InetAddress:表示ip的类
        //获取对象,一台电脑的对象
        InetAddress address = InetAddress.getByName("yi");//192.168.137.1
        //System.out.println(address);

        String name = address.getHostName();
        //System.out.println(name);

        String ip = address.getHostAddress();
        //System.out.println(ip);

        //端口号：两个字节，0~65535，用1024以上的端口号，一个端口只能被一个应用程序使用

        //协议：osi参考模型
        //TCP/IP参考模型：应用层， 传输层， 网络层，  物理链路层
        //传输层的协议：  UDP协议：用户数据报协议，UDP是面向无连接通信协议，速度快，有大小限制一次最多发64k，数据不安全，易丢失数据
        //             TCP协议：传输控制协议，是面向连接的通信协议，速度慢，没有大小限制，数据安全

        //UDP发送数据：1.创建发送端的DatagramSocket对象
        //2.数据打包DatagramPacket
        //3.发送数据
        //4.释放资源

        //创建对象：绑定端口，通过这个端口往外发送
        //空参：所有可用的端口中随机一个进行使用
        //有参：指定端口进行使用
        DatagramSocket ds=new DatagramSocket();

        //打包数据
        String str="你好";
        byte[] bytes = str.getBytes();
        InetAddress address1 = InetAddress.getByName("yi");
        int port=10086;
        DatagramPacket dp=new DatagramPacket(bytes,bytes.length,address1,port);

        //发送数据
        ds.send(dp);

        //释放资源
        ds.close();



    }
}

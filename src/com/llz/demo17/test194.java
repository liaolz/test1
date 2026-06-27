package com.llz.demo17;

import java.io.*;
import java.net.ServerSocket;
import java.net.Socket;

public class test194 {
    public static void main(String[] args) throws IOException {
        //TCP通信协议：在通信的两端各建立一个Socket对象，通信之前要确保链接已经建立，通过Socket产生IO流来进行网络通信

        //客户端：1.创建Socket对象  2.获取输出流，写数据，OutputStream  3.释放资源

        //在创建对象的时候会同时连接服务器，如果连接不上会报错
        //三次握手协议确保连接建立
        Socket socket=new Socket("192.168.137.1",10000);

        OutputStream os = socket.getOutputStream();
        os.write("你好".getBytes());

        os.close();
        socket.close();
        //四次挥手协议确保断开连接，并且保证连接通道里面的数据已经处理完毕了



        //服务端:1.创建对象ServerSocket 2.监听客户端连接，返回Socket对象  3.获取输入流，读数据  4.释放资源
        //同样先运行服务端即接收端，在运行输出端

        //创建对象绑定的端口要和发送端一致，不然还是不能连接
        ServerSocket ss=new ServerSocket(10000);

        Socket socket2 = ss.accept();

        //这样读取数据的时候，中文会有乱码，要用字符流
//        InputStream is = socket2.getInputStream();
//        InputStreamReader isr = new InputStreamReader(is);
//        BufferedReader br = new BufferedReader(isr);

        BufferedReader br=new BufferedReader(new InputStreamReader(socket2.getInputStream()));
        int b;
        while((b=br.read())!=-1){
            System.out.print((char)b);
        }

        br.close();
        socket2.close();




        //三次握手：1.客户端向服务端发送连接请求 2.服务器向客户端返回请求 3.客户端再次发送确认信息
        //四次挥手：1.客户端向服务器发送取消连接请求 2.服务器返回响应，表示收到请求 3.当服务器将最后的数据处理完毕，向客户端发出确认取消 4.客户端再次发送确认信息


    }
}

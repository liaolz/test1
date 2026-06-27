package com.llz.demo17;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.OutputStream;
import java.net.Socket;

public class test196 {
    public static void main(String[] args) throws IOException {
        //接收与反馈
        //客户端：发送一条数据，接收服务器反馈的消息并打印
        //服务器：接收数据并打印，再给客户端反馈消息

        //创建对象并连接服务器
        Socket socket = new Socket("192.168.137.1",10000);

        //发送数据
        OutputStream os = socket.getOutputStream();
        String str="你好!!!";
        os.write(str.getBytes());

        //写出一个结束标记
        socket.shutdownOutput();

        //接收反馈数据
        BufferedReader br=new BufferedReader(new InputStreamReader(socket.getInputStream()));
        int b;
        while((b=br.read())!=-1){
            System.out.print((char)b);
        }

        //释放资源
        socket.close();


    }
}

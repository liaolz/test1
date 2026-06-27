package com.llz.demo17;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.OutputStream;
import java.net.ServerSocket;
import java.net.Socket;

public class test196_2 {
    public static void main(String[] args) throws IOException {
        //创建对象并绑定端口
        ServerSocket ss=new ServerSocket(10000);

        //等待客户端连接
        Socket socket = ss.accept();

        //接收数据
        BufferedReader br=new BufferedReader(new InputStreamReader(socket.getInputStream()));
        int b;
        //read方法会从通道中读取数据
        //但是需要一个结束标记，此处的循环才会停止，否则，程序就会一直停在read方法这里，等待读取下面的数据
        while((b=br.read())!=-1){
            System.out.print((char)b);
        }

        //回写数据,输出反馈
        String str="已经收到了！";
        OutputStream os = socket.getOutputStream();
        os.write(str.getBytes());

        //释放资源
        socket.close();
        ss.close();

    }
}

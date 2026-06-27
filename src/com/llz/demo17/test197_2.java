package com.llz.demo17;

import java.io.*;
import java.net.ServerSocket;
import java.net.Socket;
import java.util.UUID;

public class test197_2 {
    public static void main(String[] args) throws IOException {

        //但是每一次都是保存到同一个文件中，每一次都会覆盖，UUID类
        String str = UUID.randomUUID().toString().replace("-", "");
        //System.out.println(str);//e444ab8379fe492a82effa46e5906e6b

        //只需要在服务端把要保存的文件名替换即可


        //1.创建对象
        ServerSocket ss=new ServerSocket(10000);
        BufferedOutputStream bos=new BufferedOutputStream(new FileOutputStream("D:\\idea\\test\\test1\\src\\com\\llz\\demo17\\serverdiy\\a.png"));

        //2.等待客户端连接
        Socket socket = ss.accept();

        //3.接收数据并保存
        BufferedInputStream bis=new BufferedInputStream(socket.getInputStream());
        int len;
        byte[] bytes=new byte[1024];
        while((len=bis.read(bytes))!=-1){
            bos.write(bytes,0,len);
        }

        //4.回写数据
        BufferedWriter bw=new BufferedWriter(new OutputStreamWriter(socket.getOutputStream()));
        bw.write("接收完毕");
        bw.newLine();
        bw.flush();


        bis.close();
        socket.close();



    }
}

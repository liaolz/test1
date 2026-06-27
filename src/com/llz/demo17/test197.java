package com.llz.demo17;

import java.io.*;
import java.net.Socket;

public class test197 {
    public static void main(String[] args) throws IOException {
        //客户端：将本地文件上传到服务器，接收服务器的反馈
        //服务器：接收客户端上传的文件，上传完毕后给出反馈

        //1.先将本地文件的数据读取出来
        BufferedInputStream bis = new BufferedInputStream(new FileInputStream("D:\\idea\\test\\test1\\src\\com\\llz\\demo17\\clientdiy\\lll.png"));

        //2.创建网络传输对象
        Socket socket = new Socket("192.168.137.1", 10000);

        //3.传输数据
        BufferedOutputStream bos = new BufferedOutputStream(socket.getOutputStream());
        byte[] bytes = new byte[1024];
        int len;
        while ((len = bis.read(bytes)) != -1) {
            bos.write(bytes, 0, len);
        }
        bos.flush();

        //往服务器写出结束标记
        socket.shutdownOutput();

        //4.接收服务器的回写数据
        BufferedReader br=new BufferedReader(new InputStreamReader(socket.getInputStream()));
        String line = br.readLine();
        System.out.println(line);

        socket.close();
        bis.close();

    }
}

package com.llz.demo15IO;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.util.zip.ZipEntry;
import java.util.zip.ZipInputStream;

public class test170 {
    public static void main(String[] args) throws IOException {
        //高级流：解压缩流，压缩流，是字节流
        //解压缩流 （输入流）  压缩流 （输出流）

        //解压缩流
        //压缩包里面的每一个文件，是一个ZipEntry， 解压就是把每一个ZipEntry按照层级拷贝到本地另一个文件中

        //1.先创建一个File表示要解压的压缩包
        File src=new File("D:\\idea\\test\\test2\\aaaz.zip");
        //2.创建一个File表示解压的目的地
        File dest=new File("D:\\idea\\test\\test2\\fff");
        //调用文件
        unzip(src,dest);


    }

    //定义一个方法用来解压
    public static void unzip(File src, File dest) throws IOException {
        //解压的本质就是把压缩包里面的每一个文件或文件夹，按照层级拷贝

        //创建一个解压缩流用来读取压缩包中的数据
        ZipInputStream zis=new ZipInputStream(new FileInputStream(src));
        //先获取压缩包中的每一个ZipEntry对象
        ZipEntry entry;
        while((entry=zis.getNextEntry())!=null){
            System.out.println(entry.getName());
            //是文件夹，需要在目的地创建一个同样的文件夹
            //是文件，需要读取到目的地的文件夹中，按照层级目录
            //判断是否是文件夹
            if(entry.isDirectory()){
                File dir=new File(dest,entry.getName());
                dir.mkdirs();
            }else{
                FileOutputStream fos=new FileOutputStream(new File(dest,entry.getName()));
                int b;
                while((b=zis.read())!=-1){
                    fos.write(b);
                }
                fos.close();
                //表示在压缩包中的一个文件处理完毕
                zis.closeEntry();
            }
        }
        zis.close();
    }
}

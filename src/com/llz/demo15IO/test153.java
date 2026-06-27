package com.llz.demo15IO;

import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;

public class test153 {
    public static void main(String[] args) throws IOException {
        //大文件拷贝
        //创建对象
        FileInputStream fis = null;
        FileOutputStream fos = null;
        try {
            fis = new FileInputStream("");
            fos = new FileOutputStream("");

            //拷贝
            int len;
            byte[] bytes = new byte[1024 * 1024 * 5];
            while ((len = fis.read(bytes)) != -1) {
                fos.write(bytes, 0, len);
            }

        } catch (IOException e) {
            e.printStackTrace();
        } finally {
            //释放资源
            if (fos != null) {
                try {
                    fos.close();
                } catch (IOException e) {
                    e.printStackTrace();
                }
            }

            if (fis != null) {
                try {
                    fis.close();
                } catch (IOException e) {
                    e.printStackTrace();
                }
            }

        }


        //try...catch异常处理
        //finally:finally里面的代码一定会执行，除非虚拟机停止，因此把释放资源放到finally
        //JDK7和JDK9对于try...catch又有新的处理方式，实现了autoCloseable接口，在特定情况自动关闭


    }
}

package com.llz.demo15IO;

import org.apache.commons.io.FileUtils;

import java.io.File;
import java.io.IOException;

public class test172 {
    public static void main(String[] args) throws IOException {
        //工具包：Commons-io
        //Hutool工具包

        File f1=new File("");
        File f2=new File("");
        //把f1的所有文件都复制过去，也包括了f1本身
        FileUtils.copyDirectoryToDirectory(f1,f2);

    }
}

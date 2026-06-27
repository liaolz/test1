package com.llz.demo15IO;

import java.io.*;
import java.util.Map;
import java.util.Properties;
import java.util.Set;

public class test180 {
    public static void main(String[] args) throws IOException {
        //properties配置文件：所有数据按照键值对存储
        //是一个双列集合，拥有Map集合所有特点，可以把数据按照键值对的形式写到配置文件中，也可以读取

        Properties prop = new Properties();

        //虽然可以往Properties中添加任意类型数据，但一般添加字符串
//        prop.put("aaa","111");
//        prop.put("bbb","123");
//        prop.put("kkk","555");
//        prop.put("sss","888");

        //System.out.println(prop);

//        Set<Object> keys = prop.keySet();
//        for (Object key : keys) {
//            System.out.println(key + ":" + prop.get(key));
//        }
//
//        Set<Map.Entry<Object, Object>> entries = prop.entrySet();
//        for (Map.Entry<Object, Object> entry : entries) {
//            System.out.println(entry.getKey() + "=" + entry.getValue());
//        }
//        prop.forEach((key, value) -> {
//            System.out.println(key + ":" + value);
//        });


        //Properties跟IO流结合的操作

       // FileOutputStream fos = new FileOutputStream("D:\\idea\\test\\test1\\src\\com\\llz\\demo15IO\\myproperties.txt");
        //写入文件中，后面参数是注释
       // prop.store(fos, "test");
       // fos.close();

        FileInputStream fis = new FileInputStream("D:\\idea\\test\\test1\\src\\com\\llz\\demo15IO\\myproperties.txt");
        prop.load(fis);
        fis.close();
        System.out.println(prop);


//        BufferedWriter bw =new BufferedWriter(new FileWriter(""));
//        Set<Map.Entry<Object, Object>> entries = prop.entrySet();
//        for (Map.Entry<Object, Object> entry : entries) {
//            bw.write(entry.getKey()+":"+entry.getValue());
//            bw.newLine();
//        }
//        bw.close();


    }
}

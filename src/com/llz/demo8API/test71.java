package com.llz.demo8API;

import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class test71 {
    public static void main(String[] args) {
        String str="Java自从95年问世以来，经历了很多版本，目前公司使用最多的是Java8和Java11,"+"因为这两个是长期支持版本，下一个长期支持的版本是Java17";
        //?表示前面的数据Java   =表示Java后面要跟随的数据    但是在获取时只获取前半部分
        //打印时后面部分不打印出来
        String regex1="((?i)Java)(?=8|11|17)";
        //打印时后面部分打印出来
        String regex2="((?i)Java)(8|11|17)";
        String regex3="((?i)Java)(?:8|11|17)";
        //打印不含后面部分的的
        String regex4="((?i)Java)(?!8|11|17)";

        Pattern p=Pattern.compile(regex4);
        Matcher m=p.matcher(str);
        while(m.find()){
            System.out.println(m.group());
        }



        String s="abbbbbbbbbbbbbbbbbbbbbbbbbb";
        //贪婪爬取：在爬取时尽可能多的获取数据，   默认贪婪爬取
        //非贪婪爬取：在爬取时尽可能少的获取数据，       在+  *后面加上？
        String regex5="ab+?";
        Pattern p2=Pattern.compile(regex5);
        Matcher m2=p2.matcher(s);
        while(m2.find()){
            System.out.println(m2.group());
        }


        String s2="小诗诗adhdbcsbaja12312小丹丹ajdabcacbc1294小慧慧";
        //方法创建了文本解析器的对象，有满足的就用第二个参数替换
        String result = s2.replaceAll("[\\w&&[^_]]+", "vs");
        System.out.println(result);

        String[] arr = s2.split("[\\w&&[^_]]+");
        for (int i = 0; i < arr.length; i++) {
            System.out.println(arr[i]);
        }

    }
}

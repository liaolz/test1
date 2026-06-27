package com.llz.demo8API;

import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class test70 {
    public static void main(String[] args) {

        String str="Java自从95年问世以来，经历了很多版本，目前公司使用最多的是Java8和Java11,"+"因为这两个是长期支持版本，下一个长期支持的版本是Java17";

        //method(str);

        Pattern p = Pattern.compile("Java\\d{0,2}");
        Matcher m = p.matcher(str);
        //循环获取
        while (m.find()) {
            String s = m.group();
            System.out.println(s);
        }

    }

    private static void method(String str) {
        //Pattern:表示正则表达式
        //Matcher:文本匹配器，按照正则表达式的规则去读取字符串，从头开始读取     在大串中去找符合规则的子串

        //获取正则表达式对象
        Pattern p = Pattern.compile("Java\\d{0,2}");
        //获取文本匹配器对象
        Matcher m=p.matcher(str);
        //拿着文本匹配器从头开始读取，如果有返回true，并记录子串的起始索引和结束索引加一
        boolean b = m.find();
        //方法会根据find方法记录的索引进行字符串截取
        //subString(起始索引，结束索引) 包头不包尾
        String s = m.group();
        System.out.println(s);

        //在第二次调用后会继续读取
        b=m.find();
        String s1=m.group();
        System.out.println(s1);
    }
}

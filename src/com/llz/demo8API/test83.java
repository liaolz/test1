package com.llz.demo8API;

import java.util.Scanner;

public class test83 {
    public static void main(String[] args) {
        //将字符串形式的数据转换成整数类型,  字符串只能是数字，不能有其他字符  最少一位，最多十位   0不能开头
        Scanner sc = new Scanner(System.in);
        System.out.println("请输入一段字符串");
        String s = sc.nextLine();
        //校验：先把异常的数据进行过滤
        //使用正则表达式
        if (!s.matches("[1-9]\\d{0,9}")) {
            //错误的数据
            System.out.println("数据格式有误");
        } else {
            System.out.println("数据格式正确");
            //先定义一个变量用来存储最终的结果
            int num = 0;
            //遍历字符串的到每一个字符
            char[] chars = s.toCharArray();
            for (int i = 0; i < chars.length; i++) {
                //'1'-'0'   49-48=1
                int j = chars[i] - '0';
                num = num * 10 + j;
            }
            System.out.println(num);
        }

    }
}



/*char[] chars = s.toCharArray();
 for (int i = 0; i < chars.length; i++) {
            if(chars[i]<'0'||chars[i]>'9'){
                System.out.println("不能有其他字符，只能是数字");
            }
        }
        if(s.length()>10){
            System.out.println("字符串长度不符合要求，应为1~10位");
        }
        if(chars[0]=='0'){
            System.out.println("字符串不能以0开头");
        }*/
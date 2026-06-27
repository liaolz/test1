package com.llz.demo5String;

import java.util.Random;

public class test48 {
    public static void main(String[] args) {
        //生成验证码，但是数字位置任意
        Random r = new Random();
        //定义数组存大小写字母
        char[] chars = new char[52];
        for (int i = 0; i < chars.length; i++) {
            if (i < 26) {
                chars[i] = (char) (65 + i);
            } else {
                chars[i] = (char) (97 + i - 26);
            }
        }

        //把字母和数字插入
        String str = "";
        for (int i = 0; i < 4; i++) {
            int index = r.nextInt(chars.length);
            str = str + chars[index];
        }
        int num = r.nextInt(10);
        str = str + num;
        //随机打乱
        //定义一个字符数组
        char[] chars2 = str.toCharArray();
        int index = r.nextInt(chars2.length - 1);
        char temp = chars2[index];
        chars2[index] = chars2[4];
        chars2[4] = temp;
        //打印
        String result = new String(chars2);
        System.out.println(result);
    }
}

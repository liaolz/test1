package com.llz.demo5String;

import java.util.Scanner;

public class test50 {
    public static void main(String[] args) {
        /*给你一个字符串s，由若干单词组成，单词前后用一些空格字符隔开，返回最后一个单词的长度
         输入hello world,则结果是5       */
        //倒着遍历，遇到空格就停止，遍历的次数就是长度
        Scanner sc = new Scanner(System.in);
        System.out.println("请输入一段字符串");
        String s = sc.nextLine();
        int length = lengthOfLastWord(s);
        System.out.println(length);
    }

    //定义一个方法
    //使得从字符串的最后一个开始判断
    //当最后一个是空格时就跳过,直到遇到第一个字母，就开始遍历，直到遇到空格
    public static int lengthOfLastWord(String s) {
        int length = 0;
        int i = s.length() - 1;
        while (i >= 0 && s.charAt(i) == ' ') {
            i--;
        }
        while (i >= 0 && s.charAt(i) != ' ') {
            length++;
            i--;
        }
        return length;
    }
}

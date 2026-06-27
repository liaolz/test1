package com.llz.demo8API;

public class test72 {
    public static void main(String[] args) {
        //  \\组号 表示把第x组的内容再拿出来用一次
        //以左括号为准，第一个左括号是第一组
        String regex1 = "(.).+\\1";
        System.out.println("a123a".matches(regex1));
        System.out.println("q123b".matches(regex1));

        String regex2 = "(.+).+\\1";
        System.out.println("abc123abc".matches(regex2));
        System.out.println("abc123adc".matches(regex2));

        //*表示出现0次或多次
        String regex3 = "((.)\\2*).+\\1+";
        System.out.println("aaa123aaa".matches(regex3));
        System.out.println("aaa123aab".matches(regex3));

        String str = "我要学学编编编编程程程程程程";
        //$1表示替换成原来字符的第一组，正则内部用\\，外部用$     捕获分组
        String result = str.replaceAll("(.)\\1+", "$1");
        System.out.println(result);

        //非捕获分组：不占用组号，仅仅把数据括起来，(?:)** (?=) (?!)


    }
}
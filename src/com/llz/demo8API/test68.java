package com.llz.demo8API;

public class test68 {
    public static void main(String[] args) {
        String qq = "12345678911";
        System.out.println(checkQQ(qq));

        //正则表达式
        //校验变量是否满足某种规则
        //爬虫，在一段文本中查找满足要求的内容
        System.out.println(qq.matches("[1-9]\\d{5,19}"));
        /*这些都是判断一个字符，要判断多个要写多个表达式
         * 1.[abc]：只能是a b c            2.[^abc]:除了abc之外的任意字符
         * 3.[a-zA-Z]：a-z或 A-Z范围中的任意一个包括a z A Z
         * 4.[a-d[m-p]]：a-d 或m-p        5.[a-z&&[def]]:a-z和def的交集，就是def
         * 6.[a-z&&[^bc]]:a-z和不包含bc的交集,等同于[ad-z] [a[d-z]]
         * 7.[a-z&&[^m-p]]:a到z并且不包括m-p
         *8.  .:表示任意字符               9.\d:表示一个数字0-9
         *10.\D:表示非数字^0-9             11.\s:表示一个空白符号，空格，制表符
         *12.\S:表示非空白字符[^\s]          13.\w:表示[a-zA-Z_0_9]
         *14.\W:表示非单词字符[^\w]
         *
         * X?:X表达式,一次或多次              X* :表示X0次或多次
         *X+：一次或多次                     X{n}:表示正好n次
         *X{n,}至少n次                     X{n,m}:表示n~m次
         * */

        System.out.println("ab".matches("[abc]"));  //false,只能出现一次
        System.out.println("&".matches("[a-z&&[def]]"));//false
        System.out.println("&".matches("[a-z&[def]]"));//true ,当&&只有一个时没有含义，表示符号

        //    \表示转义字符，  改变后面那个字符原本的含义
        //打印"
        System.out.println("\"");  //此时\表示转义字符，改变了后面那个双引号原本的含义

        //  \\d表示任意一个数字
        System.out.println("5".matches("\\d"));


    }

    public static boolean checkQQ(String qq) {
        //先判断一些异常的，使代码简便，不用重复嵌套
        if (qq.length() < 6 || qq.length() > 20) {
            return false;
        }
        char[] chars = qq.toCharArray();
        if (qq.startsWith("0")) {
            return false;
        }
        for (int i = 0; i < chars.length; i++) {
            if (chars[i] < '0' && chars[i] > '9') {
                return false;
            }
        }
        return true;
    }
}

package com.llz.demo5String;

import java.util.Scanner;

public class test45 {
    public static void main(String[] args) {
        /*键盘录入一个字符串
        要求1：长度小于等于9
        要求2：只能是数字
        将内容变为罗马数字
        Ⅰ-1 Ⅱ-2 Ⅲ-3 Ⅳ-4 Ⅴ-5 Ⅵ-6 Ⅶ-7 Ⅷ-8 Ⅸ-9
        注意罗马数字没有0，若包含0可以变成“”*/
        //键盘录入
        Scanner sc = new Scanner(System.in);
        String str;
        while (true) {
            System.out.println("请输入一段字符串");
            str = sc.next();
            //校验
            boolean flag = checkStr(str);
            if (flag) {
                break;
            } else {
                System.out.println("输入不符合要求，请重新输入");
                continue;
            }
        }

        //转换
        int length = str.length();
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < length; i++) {
            char ch = str.charAt(i);
            int number = ch - 48;
            String s = changerLuoMa(number);
            sb.append(s);
        }

        //返回为字符串打印
        System.out.println(sb.toString());
    }

    public static boolean checkStr(String str) {
        if (str.length() > 9) {
            return false;
        }
        for (int i = 0; i < str.length(); i++) {
            char ch = str.charAt(i);
            if (ch < '0' || ch > '9') {
                return false;
            }
        }
        return true;
    }

    //还可以利用switch
    public static String changerLuoMa(int num) {
        String[] arrStr = {"", "Ⅰ", "Ⅱ", "Ⅲ", "Ⅳ", "Ⅴ", "Ⅵ", "Ⅶ", "Ⅷ", "Ⅸ",};
        return arrStr[num];
    }

    //第二种
    public static String changerLuoMa(char number) {
        String str = switch (number) {
            case '0' -> "";
            case '1' -> "Ⅰ";
            case '2' -> "Ⅱ";
            case '3' -> "Ⅲ";
            case '4' -> "Ⅳ";
            case '5' -> "Ⅴ";
            case '6' -> "Ⅵ";
            case '7' -> "Ⅶ";
            case '8' -> "Ⅷ";
            case '9' -> "Ⅸ";
            default -> "";
        };
        return str;
    }
}

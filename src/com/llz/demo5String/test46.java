package com.llz.demo5String;

public class test46 {
    public static void main(String[] args) {
        /*给定两个字符串，A和B
        将A旋转，将A最左边的字符移动到最右边
        在若干次操作后，A能变为B，则返回true*/

        //定义两个字符串
        String strA = "abcde";
        String strB = "cdeab";
        //旋转字符串
        boolean flag = false;
        for (int i = 0; i < strA.length(); i++) {
            strA = rotate(strA);
            if (strA.equals(strB)) {
                flag = true;
                break;
            }
        }
        System.out.println(flag);
    }

    //旋转字符串，将左侧的字符串移动到右侧
    public static String rotate(String s) {
        //如果要修改字符串的内容有两个办法
        //1.用subString进行截取，把左边的字符截取出来拼接到右边
        //2.可以把字符串先变成一个字符数组，然后调整
        char ch = s.charAt(0);
        StringBuilder sb = new StringBuilder(s.substring(1));
        return sb.append(ch).toString();
    }

    public static String ro(String s) {
        //也是旋转
        char first = s.charAt(0);
        String end = s.substring(1);
        return first + end;
    }

    public static String rota(String s) {
        //用字符数组
        char[] arr = s.toCharArray();
        //拿到0索引的字符
        char first = arr[0];
        //把剩余的数组依次往前移
        for (int i = 1; i < arr.length; i++) {
            arr[i - 1] = arr[i];
        }
        arr[arr.length-1] = first;
        return new String(arr);
    }
}

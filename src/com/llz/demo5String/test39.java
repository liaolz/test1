package com.llz.demo5String;

public class test39 {
    public static void main(String[] args) {
        //手机号屏蔽
        //substring(int beginIndex,int endIndex) 截取部分  注意包头不包尾 返回截取的部分
        //substring(int beginIndex) 截取到末尾

        //得到一个手机号码
        String phoneNumber = "18874182500";
        //截取手机号码
        String start = phoneNumber.substring(0, 3);
        String end = phoneNumber.substring(7);
        //拼接
        String result = start + "****" + end;
        //打印
        // System.out.println(result);

        //身份证信息查看
        //1.定义一个字符串来记录身份证号码
        String id = "430223202511240231";

        //2.获取信息
        String year = id.substring(6, 10);
        String month = id.substring(10, 12);
        String day = id.substring(12, 14);

        System.out.println("人物信息为：");
        System.out.println("出生年月日"+year+"年"+month+"月"+day+"日");
        //获取性别
        char gender = id.charAt(16);
        //利用ASCII码表
        //0-->48 1-->49 2-->50 3-->51 4-->52
        //'3'-48=3
        int num = gender - 48;

        if (num % 2 == 0) {
            System.out.println("性别为：女");
        } else {
            System.out.println("性别为：男");
        }

    }
}

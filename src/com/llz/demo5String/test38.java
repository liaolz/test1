package com.llz.demo5String;

import java.util.Scanner;

public class test38 {
    public static void main(String[] args) {
        //金额转换，将数字转换为大写数字
        //查表法：将大写数字放到数组中，定义一个长度为10的数组，根据数字得到索引*******************
        //1.键盘录入一个金额
        Scanner sc = new Scanner(System.in);
        System.out.println("请输入一个金额");
        int money = sc.nextInt();
        while (true) {
            if (money >= 0 && money <= 9999999) {
                break;
            } else {
                System.out.println("金额无效");
            }
        }

        //定义一个变量用来表示钱的大写
        String moneyStr = "";

        //2.得到money里面的每一位,再转成中文
        while (money != 0) {
            int num = money % 10;
            String capitalNumber = getCapitalNumber(num);
            //把转换之后的大写拼接到moneyStr中
            moneyStr = capitalNumber + moneyStr;
            //""+"伍"="伍",第一次循环结束后：moneyStr"伍"
            //"伍"+"叁"="伍叁",第二次循环结束后：moneyStr+"伍叁"
            //所以需要换一下位置**********

            //去掉刚刚获取的数据
            money = money / 10;

        }

        //3.在前面补成七位
        int count = 7 - moneyStr.length();
        for (int i = 0; i < count; i++) {
            moneyStr = "零" + moneyStr;
        }

        //4.插入单位
        String[] arr = {"佰", "拾", "万", "千", "佰", "拾", "元"};

        //便利monyStr，依次得到每一位
        //然后把arr的单位插进去

        String result = "";
        for (int i = 0; i < moneyStr.length(); i++) {
            char c = moneyStr.charAt(i);
            //把大写的数字和单位拼接
            result = result + c + arr[i];
        }

        //5.打印结果
        System.out.println(result);
    }

    //定义一个方法把数字变成大写的中文
    //1--壹
    public static String getCapitalNumber(int number) {
        //定义数组，让大写数字与数字产生对应关系
        String[] arr = {"零", "壹", "贰", "叁", "肆", "伍", "陆", "柒", "捌", "玖"};
        //返回结果
        return arr[number];
    }
}

package com.llz.demo3fangfa;

import java.util.Scanner;

public class test17 {
    public static void main(String[] args) {
        //机票打折系统
        Scanner sc = new Scanner(System.in);
        System.out.println("请输入机票原价");
        double ticket = sc.nextInt();
        System.out.println("请输入月份");
        int month = sc.nextInt();
        System.out.println("请输入要购买的舱位（0：头等舱，1：经济舱）");
        int seat = sc.nextInt();

        //快捷键 ctrl+alt+m快捷抽取相同的部分，自动生成方法
        if (5 <= month && month <= 10) {
            //旺季
            ticket = getPrice(ticket, seat, 0.9, 0.85);
        } else if ((1 <= month && month <= 4) || 11 <= month && month <= 12) {
            //淡季
            ticket = getPrice(ticket, seat, 0.7, 0.65);
        } else {
            System.out.println("月份输入错误");
        }
        System.out.println("票的价格是" + ticket);
    }

    //优化代码
    public static double getPrice(double ticket, int seat, double v0, double v1) {
        if (seat == 0) {
            ticket = ticket * v0;
        } else if (seat == 1) {
            ticket = ticket * v1;
        } else {
            System.out.println("没有这个舱位");
        }
        return ticket;
    }
}

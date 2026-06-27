package com.llz.demo8API;

import java.util.ArrayList;
import java.util.Scanner;


public class test82 {
    public static void main(String[] args) {
        //键盘录入1~100的整数，添加到集合，知道集合所有数据和超过200

        //定义一个集合
        ArrayList<Integer> list = new ArrayList<>();
        Scanner sc = new Scanner(System.in);
        int sum = 0;
        //键盘录入添加到集合
        while (true) {
            System.out.println("请输入一个整数");
            String str = sc.nextLine();
            int num = Integer.parseInt(str);
            if (num < 0 || num > 100) {
                System.out.println("当前数据不在范围1~100，请重新输入");
                continue;
            }
            //自动装箱了
            list.add(num);
            sum = getSum(list);
            //判断
            if (sum >= 200) {
                System.out.println("集合中数据和以满足要求");
                break;
            }
        }
        System.out.println(list);
    }

    private static int getSum(ArrayList<Integer> list) {
        int sum = 0;
        for (int i = 0; i < list.size(); i++) {
            sum += list.get(i);
        }
        return sum;
    }
}

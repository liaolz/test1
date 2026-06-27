package com.llz.demo13yichang;

import java.util.Scanner;

public class test141 {
    public static void main(String[] args) {
        //键盘录入姓名和名字，姓名长度的范围；3~10   年龄的范围：18~40，超出这个范围的是异常数据，需要重新录入，一直到录入正确为止
        //考虑用户录入的所有情况，录入年龄时录入了abc等情况

        //1.创建键盘录入对象
        Scanner sc=new Scanner(System.in);
        //2.创建对象
        GirlFriend gf=new GirlFriend();
        //3.接收信息
        while (true) {
            try {
                System.out.println("请录入姓名：");
                String name=sc.nextLine();
                gf.setName(name);
                System.out.println("请录入年龄");
                String ageStr=sc.nextLine();
                int age=Integer.parseInt(ageStr);
                gf.setAge(age);
                //如果所有的数据都正确，那么就跳出循环
                break;
            } catch (NumberFormatException e) {
                //是指输入的不是数字
                System.out.println("年龄的格式有误，请输入数字");
            } catch (NameFormatException e){
                e.printStackTrace();
            } catch (AgeOutOfBoundsException e){
                e.printStackTrace();
            }
        }
        //4.打印
        System.out.println(gf);


    }
}

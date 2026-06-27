package com.llz.demo4duixiang;

public class test27 {
    public static void main(String[] args) {
        //封装：对象代表什么就封装对应的数据，并提供数据所对应的行为

        //游戏攻击的test类

        Role role1 = new Role("小乔", 100, '女');
        Role role2 = new Role("墨子", 120, '男');

        role1.showRoleInfo();
        role2.showRoleInfo();
        //回合制
        while (true) {
            //role1打role2
            role1.attack(role2);
            if (role2.getBlood() == 0) {
                System.out.println(role1.getName() + "打败了" + role2.getName());
                break;
            }
            //role2打role1
            role2.attack(role1);
            if (role1.getBlood() == 0) {
                System.out.println(role2.getName() + "打败了" + role1.getName());
                break;
            }
        }
    }
}

package com.llz.demo4duixiang;

public class test30 {
    public static void main(String[] args) {
        //计算年龄平均值并打印信息
        //定义数组
        GirlFriend[] arr = new GirlFriend[4];

        //创建对象
        GirlFriend gf1 = new GirlFriend("小诗诗", 18, "萌妹子", "吃零食");
        GirlFriend gf2 = new GirlFriend("小丹丹", 19, "萌妹子", "玩游戏");
        GirlFriend gf3 = new GirlFriend("小惠惠", 20, "萌妹子", "看书、学习");
        GirlFriend gf4 = new GirlFriend("小莉莉", 21, "憨妹子", "睡觉");
        //添加对象
        arr[0] = gf1;
        arr[1] = gf2;
        arr[2] = gf3;
        arr[3] = gf4;
        //计算平均值
        int sum = 0;
        int avg = 0;
        int count = 0;
        for (int i = 0; i < arr.length; i++) {
            GirlFriend gf = arr[i];
            sum += gf.getAge();
        }
        avg = sum / arr.length;
        for (int i = 0; i < arr.length; i++) {
            GirlFriend gf = arr[i];
            if (gf.getAge() < avg) {
                System.out.println(gf.getName() + "," + gf.getAge() + "," + gf.getGender() + "," + gf.getHobby());
                count++;
            }
        }
        System.out.println(count + "个");
    }
}

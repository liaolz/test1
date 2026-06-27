package com.llz.demo16xiancheng;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.Random;

public class Hongbao extends Thread {
   /* //表示红包的金额和个数
    static BigDecimal money = BigDecimal.valueOf(100.0);
    static int count = 3;

    //表示红包最小的金额
    static final BigDecimal MIN = BigDecimal.valueOf(0.01);

    @Override
    public void run() {
        synchronized (Hongbao.class) {
            if (count == 0) {
                //红包被抢完了
                System.out.println(getName() + "没有抢到红包");
            } else {
                //红包没有被抢完
                //定义一个变量表示中奖的金额
                BigDecimal prize;
                if (count == 1) {
                    //红包只有最后一个，中奖金额就是红包的金额
                    prize = money;
                } else {
                    //随机抽取
                    Random r = new Random();
                    //开始计算中了多少红包，最多100-（3-1）*MIN
                    double bounds = money.subtract(BigDecimal.valueOf(count-1)).multiply(MIN).doubleValue();
                    prize = BigDecimal.valueOf(r.nextDouble(bounds));
                }
                //设置抽中红包，小数点后两位，四舍五入
                prize=prize.setScale(2, RoundingMode.HALF_UP);
                //此时，再将红包的金额和个数减掉
                money = money.subtract(prize);
                count--;
                System.out.println(getName() + "抢到了" + prize + "元");
            }
        }
    }*/


    //没有精确运算

    //表示红包的金额和个数
    static double money = 100;
    static int count = 3;

    //表示红包最小的金额
    static final double MIN = 0.01;

    @Override
    public void run() {
        synchronized (Hongbao.class) {
            if (count == 0) {
                //红包被抢完了
                System.out.println(getName() + "没有抢到红包");
            } else {
                //红包没有被抢完
                //定义一个变量表示中奖的金额
                double prize = 0;
                if (count == 1) {
                    //红包只有最后一个，中奖金额就是红包的金额
                    prize = money;
                } else {
                    //随机抽取
                    Random r = new Random();
                    //开始计算中了多少红包，最多100-（3-1）*MIN
                    double bounds = money - (count - 1) * MIN;
                    prize = r.nextDouble(bounds);
                    //假如是小于0.01的直接将其赋值为0.01
                    if (prize < MIN) {
                        prize = MIN;
                    }
                }
                //此时，再将红包的金额和个数减掉
                money = money - prize;
                count--;
                System.out.println(getName() + "抢到了" + prize + "元");
            }
        }
    }

}

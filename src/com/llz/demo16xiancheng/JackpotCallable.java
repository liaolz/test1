package com.llz.demo16xiancheng;

import java.util.ArrayList;
import java.util.Collections;
import java.util.concurrent.Callable;

public class JackpotCallable implements Callable<Integer> {
    ArrayList<Integer> list;

    public JackpotCallable(ArrayList<Integer> list) {
        this.list = list;
    }

    @Override
    public Integer call() throws Exception {
        ArrayList<Integer> boxPrize = new ArrayList<>();
        while (true) {
            synchronized (Jackpot2.class) {
                if (list.size() == 0) {
                    System.out.println(Thread.currentThread().getName() + boxPrize + "最大值是" + max(boxPrize) + "总计额为" + getSum(boxPrize));
                    break;
                } else {
                    Collections.shuffle(list);
                    Integer prize = list.remove(0);
                    boxPrize.add(prize);
                }
            }
            Thread.sleep(10);
        }
        //把集合的最大值返回
        if (boxPrize.size() == 0) {
            return 0;
        } else {
            return max(boxPrize);
        }
    }

    static int max(ArrayList<Integer> list) {
        int max = 0;
        for (Integer i : list) {
            if (i > max) {
                max = i;
            }
        }
        return max;
    }

    static int getSum(ArrayList<Integer> list) {
        int sum = 0;
        for (Integer i : list) {
            sum += i;
        }
        return sum;
    }
}

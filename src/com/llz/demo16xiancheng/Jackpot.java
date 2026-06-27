package com.llz.demo16xiancheng;

import java.util.ArrayList;
import java.util.Collections;

public class Jackpot extends Thread {

    ArrayList<Integer> list;

    public Jackpot(ArrayList<Integer> list) {
        this.list = list;
    }

    @Override
    public void run() {
        while (true) {
            synchronized (Jackpot.class) {
                if (list.size() == 0) {
                    break;
                } else {
                    Collections.shuffle(list);
                    System.out.println(getName() + "又产生了一个" + list.get(0) + "元大奖");
                    list.remove(0);
                }
            }
            //让结果均匀一点
            try {
                Thread.sleep(10);
            } catch (InterruptedException e) {
                throw new RuntimeException(e);
            }
        }
    }
}

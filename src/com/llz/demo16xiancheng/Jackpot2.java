package com.llz.demo16xiancheng;

import java.util.ArrayList;
import java.util.Collections;

public class Jackpot2 extends Thread {
    ArrayList<Integer> list;

    public Jackpot2(ArrayList<Integer> list) {
        this.list = list;
    }

//    //线程一的抽奖结果
//    static ArrayList<Integer> prizeList1=new ArrayList<>();
//    //线程二的抽奖结果
//    static ArrayList<Integer> prizeList2=new ArrayList<>();

    @Override
    public void run() {
        ArrayList<Integer> boxPrize=new ArrayList<>();
        while (true) {
            synchronized (Jackpot2.class) {
                if(list.size()==0){
//                    if("抽奖箱一".equals(getName())){
//                        System.out.println("抽奖箱一："+prizeList1+"最大值是"+max(prizeList1)+"总计额为"+getSum(prizeList1));
//                    }else{
//                        System.out.println("抽奖箱二："+prizeList2+"最大值是"+max(prizeList2)+"总计额为"+getSum(prizeList2));
//                    }
                    System.out.println(getName()+boxPrize+"最大值是"+max(boxPrize)+"总计额为"+getSum(boxPrize));
                    break;
                }else{
                    Collections.shuffle(list);
                    Integer prize = list.remove(0);
//                    if("抽奖箱一".equals(getName())){
//                        prizeList1.add(prize);
//                    }else if("抽奖箱二".equals(getName())){
//                        prizeList2.add(prize);
//                    }
                    boxPrize.add(prize);
                }
            }
            try {
                Thread.sleep(10);
            } catch (InterruptedException e) {
                throw new RuntimeException(e);
            }
        }
    }

    static int max(ArrayList<Integer> list){
        int max=0;
        for (Integer i : list) {
            if(i>max){
                max=i;
            }
        }
        return max;
    }

    static int getSum(ArrayList<Integer> list){
        int sum=0;
        for (Integer i : list) {
            sum+=i;
        }
        return sum;
    }
}

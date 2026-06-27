package com.llz.demo16xiancheng;

public class Gift extends Thread {
    //表示初始礼品数量
    static int giftCount = 100;

    @Override
    public void run() {
        while (true) {
            synchronized (Gift.class) {
                if(giftCount<10){
                    break;
                }else{
                    giftCount--;
                    System.out.println(getName()+"送出了一份礼品，还剩下"+giftCount+"份");
                }
            }
        }
    }
}

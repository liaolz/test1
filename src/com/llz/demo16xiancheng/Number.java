package com.llz.demo16xiancheng;

public class Number extends Thread {
    static int number = 1;

    @Override
    public void run() {
        while (true) {
            synchronized (Number.class) {
                if (number > 100) {
                    break;
                } else {
                    if (number%2==1){
                        System.out.println(getName()+"打印数字"+number);
                    }
                    //增加要写到外面，不然不会进行下去，不管是奇数还是偶数都要增加
                    number++;
                }
            }
        }
    }
}

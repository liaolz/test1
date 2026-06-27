package com.llz.demo16xiancheng;

public class test186 {
    public static void main(String[] args) {
        //抢红包，假设100块，分成三个包，有5个人抢，红包是共享数据，
        //打印结果：xxx抢到了xx元 xxx抢到了xx元 xxx抢到了xx元 xxx没抢到 xxx没抢到

        Hongbao t1=new Hongbao();
        Hongbao t2=new Hongbao();
        Hongbao t3=new Hongbao();
        Hongbao t4=new Hongbao();
        Hongbao t5=new Hongbao();

        t1.setName("第一个人");
        t2.setName("第二个人");
        t3.setName("第三个人");
        t4.setName("第四个人");
        t5.setName("第五个人");

        t1.start();
        t2.start();
        t3.start();
        t4.start();
        t5.start();

    }
}

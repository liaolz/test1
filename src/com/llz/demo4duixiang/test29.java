package com.llz.demo4duixiang;

public class test29 {
    public static void main(String[] args) {
        //求手机价格平均值
        //创建一个数组
        Phone[] phones = new Phone[3];
        //创建对象
        Phone p1 = new Phone("小米", 1999.9, "白色");
        Phone p2 = new Phone("苹果", 9999.9, "银色");
        Phone p3 = new Phone("华为", 8999.9, "黑色");
        //添加到数组中
        phones[0] = p1;
        phones[1] = p2;
        phones[2] = p3;
        //获取平均值
        int avg = 0;
        int sum = 0;
        for (int i = 0; i < phones.length; i++) {
            Phone p = phones[i];
            sum += p.getPrice();
        }

        avg = sum / phones.length;
        double avg2 = sum * 1.0 / phones.length;
        System.out.println("平均值是:" + avg2);
    }
}

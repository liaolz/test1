package com.llz.demo4duixiang;

import java.util.Scanner;

public class test28 {
    public static void main(String[] args) {
        //创建数组
        Goods[] arr = new Goods[3];
        //创建三个商品对象
        Goods g1 = new Goods("001", "小米", 1999.9, 100);
        Goods g2 = new Goods("002", "宏碁", 6999.9, 50);
        Goods g3 = new Goods("003", "充电宝", 99.9, 200);
        //把商品添加到数组中
        arr[0] = g1;
        arr[1] = g2;
        arr[2] = g3;
      /*  for (int i = 0; i < arr.length; i++) {
            Goods goods = arr[i];
            System.out.println(goods.getId()+","+goods.getName()+","+goods.getPrice()+","+goods.getCount());
        }*/


        //创建数组
        Car[] carArr = new Car[3];
        //创建对象
        Scanner sc = new Scanner(System.in);
        for (int i = 0; i < carArr.length; i++) {
            //创建汽车对象（要写在循环里面）
            Car car = new Car();
            //录入数据
            //品牌
            System.out.println("请输入汽车品牌");
            String brand = sc.next();
            car.setBrand(brand);

            //价格
            System.out.println("请输入汽车价格");
            double price = sc.nextDouble();
            car.setPrice(price);

            //颜色
            System.out.println("请输入汽车颜色");
            String color = sc.next();
            car.setColor(color);
            //把汽车对象添加到数组中
            carArr[i] = car;
        }
        for (int i = 0; i < carArr.length; i++) {
            Car car = carArr[i];
            System.out.println(car.getBrand() + "," + car.getPrice() + "," + car.getColor());
        }
    }
}

package com.llz.demo3fangfa;

public class test14 {
    //方法在main外面，类的里面
    public static void main(String[] args) {
        double area1 = area(1.5, 6.5);
        double area2 = area(6.1, 1.7);

        if (area1 > area2) {
            System.out.println("第一个长方形更大");
        } else {
            System.out.println("第二个长方形更大");
        }
    }

    public static double area(double len, double width) {
        double result = len * width;
        return result;
    }

    //方法的重载；有同种功能的方法，方法名一样，但参数不一样（在同一个类中，参数的个数，类型，顺序不一样）
    public static double area(double ridom) {
        double result = ridom * ridom * 3.14;
        return result;
    }

    //重载
    public static void compare(byte a1, byte a2) {
        System.out.println(a1 == a2);
    }

    public static void compare(short a1, short a2) {
        System.out.println(a1 == a2);
    }

    public static void compare(int a1, int a2) {
        System.out.println(a1 == a2);
    }

    public static void compare(long a1, long a2) {
        System.out.println(a1 == a2);
    }
}

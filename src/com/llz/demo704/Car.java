package com.llz.demo704;

public class Car {
    String carName;
    int carAge;
    String carColor;
    int a=10;
    static int b=20;

    //内部类可以访问外部类的所有成员，外部类要访问，必须创建对象。
    private class Engine {
        int a=20;
        String engineName;
        int engineAge;
        public void show(){
            int a=30;
            System.out.println(carName);
            //30  :a   20:this.a   10:Car.this.a(Car.this  外部类对象的地址)
        }
    }
    //静态内部类只能访问外部类静态，创建对象访问非静态
    static class Inner{
        public static void show(){
            Car c=new Car();
            System.out.println(c.a);
            System.out.println(b);
        }
        public static void show2(){
            Car c=new Car();
            System.out.println(c.a);
            System.out.println(b);
        }
    }

    public void show4(){
        //局部内部类、局部变量
        class Inner{
            int a=30;
        }
        //创建局部内部类对象
        Inner i=new Inner();
        System.out.println(i.a);
    }


    public Engine getEngine(){
        return new Engine();
    }
    public void show(){
        System.out.println(carAge);
        Engine e = new Engine();
        System.out.println(e.engineName);
    }
}

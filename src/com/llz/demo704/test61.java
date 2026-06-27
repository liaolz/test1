package com.llz.demo704;

public class test61 {
    public static void main(String[] args) {
        PingPongAthletes pa = new PingPongAthletes();
        PingPongCoach pc = new PingPongCoach();
        BasketballAthletes ba = new BasketballAthletes();
        BasketballCoach bc = new BasketballCoach();
        pa.speak();
        pa.study();
        pc.speak();
        pc.teacher();

        //内部类：在A类的里面再定义一个类。  内部类表示的事物是外部类的一部分，单独出现没有任何意义
        Car c = new Car();
        c.carName = "宾利";
        //成员内部类（与成员变量相同）、
        //创建内部类的对象：Car.Engine ce=new Car().new Engine();
        Object inner = c.getEngine();//或者sout(c.getEngine) 方法获取
        //静态内部类：static修饰，只能访问外部类的静态变量和方法
        //Car.Inner ci=new Car.Inner();       调用静态方法： Car.Inner.shoe2();
        //局部内部类：方法里面，外界无法直接使用，要创建对象
        //匿名内部类：实现/继承关系，方法的重写，创建对象
        new Swim() {
            //实现关系
            @Override
            public void swim() {
                System.out.println("重写方法");
            }
        };    //其实是匿名内部类的对象

        new Animal() {
            //继承关系
            @Override
            public void eat() {
                System.out.println("重写");
            }
        };

        method2(
                new Animal() {

                    @Override
                    public void eat() {
                        System.out.println("吃");
                    }
                }
        );
    }


    public static void method(Inter i) {
        System.out.println("方法");//接口的多态
    }
    public static void method2(Animal a) {
        a.eat();
    }
}

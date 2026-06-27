package com.llz.demo703;

public interface Swim {
    //接口：一种规则，里面有方法要干的事情侧重于行为，有多个类有这个规则
    //不能实例化，可以单实现，也可以多实现，实现多个接口
    //成员变量：只能是常量，默认有 public static final修饰,
    int a=10;
    public abstract void swim();
    //成员方法默认用 public abstract修饰
    //接口与接口：继承关系，可以单继承也可以多继承，有重名的只要重写一次
}

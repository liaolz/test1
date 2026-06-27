package com.llz.demo704;

public class PingPongAthletes extends Athletes implements  SpeakEnglish{
    public PingPongAthletes() {
    }

    public PingPongAthletes(String name, int age) {
        super(name, age);
    }

    @Override
    public void study() {
        System.out.println("正在学习乒乓球");
    }

    @Override
    public void speak() {
        System.out.println("说英语");
    }
}

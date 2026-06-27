package com.llz.demo704;

public class PingPongCoach  extends Coach implements SpeakEnglish{
    public PingPongCoach() {
    }

    public PingPongCoach(String name, int age) {
        super(name, age);
    }

    @Override
    public void teacher() {
        System.out.println("正在教乒乓球");
    }

    @Override
    public void speak() {
        System.out.println("说英语");
    }
}

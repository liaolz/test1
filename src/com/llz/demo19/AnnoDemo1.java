package com.llz.demo19;

@MyAnno1(1)
public class AnnoDemo1 {
    @MyAnno1(1)
    String aaa;
    String bbb;

    public void method1(){
        System.out.println("method1");
    }
    @MyAnno1(1)
    public void method2(){
        System.out.println("method2");
    }
}

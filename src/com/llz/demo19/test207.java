package com.llz.demo19;

public class test207 {
    public static void main(String[] args) {
        //动态代理：无侵入式的给代码增加额外的功能
        //对象要完成的事太多，交给代理
        //对象有什么方法想被代理，代理中就要有什么方法
        //用接口来表示要代理的方法，对象和代理都要实现接口


        //外面的人想要对象唱歌
        //1.获取代理人的对象
        //ProxyUtil.creatProxy
        //2.在调用代理的唱歌方法
        //代理对象。唱歌的方法（“歌曲名”）

        //获取代理的对象
        Star star = new Star("鸡哥");
        Talent talent = ProxyUtil.creatProxy(star);

        //调用方法
        String result = talent.sing("只因你太美");
        System.out.println(result);

        talent.dance();


    }
}

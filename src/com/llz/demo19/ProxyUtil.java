package com.llz.demo19;

import java.lang.reflect.InvocationHandler;
import java.lang.reflect.Method;
import java.lang.reflect.Proxy;

public class ProxyUtil {
    //类的作用：创建一个代理

    //外面的人想要对象唱歌
    //1.获取代理人的对象
    //ProxyUtil.creatProxy
    //2.在调用代理的唱歌方法
    //代理对象。唱歌的方法（“歌曲名”）


    //方法的作用：给对象创建一个代理
    //形参：被代理的对象
    //返回值：给对象创建的代理
    public static Talent creatProxy(Star star) {
        //参数：1.用于指定用哪个类加载器，去加载生成的代理
        //2.指定接口，这些接口用于指定生成的代理有哪些方法
        //3.用来指定生成的代理对象要干什么事情
        Talent t = (Talent) Proxy.newProxyInstance(ProxyUtil.class.getClassLoader(),//用于指定用哪个类加载器，去加载生成的代理
                new Class[]{Talent.class}, //指定接口，这些接口用于指定生成的代理有哪些方法
                //用来指定生成的代理对象要干什么事情
                new InvocationHandler() {
                    @Override
                    public Object invoke(Object proxy, Method method, Object[] args) throws Throwable {
                        //参数一：代理的对象
                        //参数二：要运行的方法
                        //参数三：调用sing方法时要传递的实参

                        if ("sing".equals(method.getName())) {
                            System.out.println("准备话筒，收钱");
                        } else if ("dance".equals(method.getName())) {
                            System.out.println("准备场地，收钱");
                        }
                        //去找对象执行对应的方法
                        return method.invoke(star, args);
                    }
                }
        );
        return t;
    }

}

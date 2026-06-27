package com.llz.demo13yichang;

public class test139 {
    public static void main(String[] args) {
        //异常
        //异常就是代表程序出现的问题
        //可以让再出现异常的情况下如何处理

        //Throwable:  Error  Exception:RuntimeException  其他异常

        //Error:代表系统级别错误（严重错误），
        //Exception:异常，代表程序可能出现的错误，通常用Exception和它的子类来封装程序出现的问题
        //RuntimeException及其子类：运行时异常，编译阶段不会出现异常提醒，运行时出现的异常，如数组索引越界异常
        //Exception的其他子类：编译时异常，编译阶段就会出现异常提醒，如日期解析异常

        //编译时异常：在编译阶段，必须手动处理，否则代码报错
        //运行时异常；在运行时异常，在编译阶段不需要处理，是代码在运行时出现的异常

        //异常可以用来查询bug的关键参考信息
        //可以作为方法内部的一种特殊返回值，以便通知调用者底层的执行情况

        //异常的处理方法
        //1.JVM默认的处理方式
        //2.自己处理
        //3.抛出异常

        //1.JVM默认处理的方式
        //把异常的名称，异常的原因及异常出现的位置等信息输出在控制台
        //程序停止运行，异常下面的代码不会再执行

        //2.自己处理  try catch关键字
        //当代码出现异常时，代码会继续执行
        int[] arr={1,2,3,4,5,6};
        try{
            //可能出现的异常
            System.out.println(arr[10]);
            //此处出现了异常，就会创建一个ArrayIndexOutOfBoundsException对象
            //拿着这个对象与catch中的比较，看是否可以被接收
            //如果能被接收，就代表该异常被捕获，执行catch里面的代码，运行完毕继续执行下面的代码
        }catch (ArrayIndexOutOfBoundsException e){
            //如果出现了ArrayIndexOutOfBoundsException异常，如何处理
            System.out.println("索引越界了");
        }
        System.out.println("执行");

        //1.如果try中没有遇到问题：      会把try里面的代码全部实现，不会执行catch里面的代码，只有当出现了异常才会执行catch里面的代码
        //2.如果try中出现了多个问题，即不止一种异常类型：  会写多个catch与之对应，并且如果存在父子关系，父类一定要写在最下面
        //在JDK7之后，可以在catch中同时捕获多个异常，中间用|，表示如果出现了A或B异常，采取同一种处理方式
        //3.如果try中遇到的问题没有被捕获：  相当于try中的代码没有起作用，最终还是虚拟机进行处理
        //4.如果try中遇到了问题，try下面的代码：   下面的代码就不会执行了，会直接跳转到对应的catch当中，执行catch里面的语句体，但是如果没有对应的catch与之对应，还是会交给虚拟机处理

        //异常常用的方法
        int[] arr2={1,2,3,4,5,6};
        try {
            System.out.println(arr2[10]);
        } catch (ArrayIndexOutOfBoundsException e) {
            //将异常的错误信息以红色字体输出在控制台
            //利用System.err.println进行输出
            //仅仅只是打印信息，不会停止程序运行
            e.printStackTrace();
        }
        System.out.println("是否执行");



    }
}

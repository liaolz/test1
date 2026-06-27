package com.llz.demo10jihe2;

import java.util.ArrayList;
import java.util.Iterator;

public class test106 {
    public static void main(String[] args) {
        //泛型：可以在编译阶段约束操作的数据类型，并进行检查
        //<>    泛型只能支持引用数据类型，包装类
        //泛型可以写在 类后面（泛型类） 方法上面（泛型方法） 接口后面（泛型接口）

        //在Java中的泛型是伪泛型，当添加的时候只是检查是否类型一致，但还是当作Object类型处理，往外获取的时候再强转
        //在Java中存在泛型，在编译成字节码的时候，会将泛型擦除，还是Object类

        //泛型中只能存储基本数据类型
        //泛型指定之后还可以存子类
        //如果不写泛型，默认Object类型

        //如果不使用泛型，默认Object类型
        ArrayList<String> list = new ArrayList<>();

        list.add("abc");
        list.add("def");
        //list.add(123);

        Iterator<String> it = list.iterator();
        while (it.hasNext()) {
            Object o = it.next();
            //不使用泛型就不能调用特有的方法
            //多态的缺点
            System.out.println(o);
        }


        //泛型类
        //当一个类中，某个变量的数据类型不确定时，就可以定义有泛型的类
        //在类名后面添加<>，括号中加上N，尖括号中可以写任意字母，可以理解为变量，不是记录数据的而是记录数据类型，可以写成：T E K V等
        MyArrayList<String> list1 = new MyArrayList<>();
        list1.add("abc");
        list1.add("def");
        System.out.println(list1);


        //泛型方法
        //方法中形参类型不确定，在修饰符后面添加泛型，但泛型方法只能在本方法中使用泛型
        ArrayList<String> list2 = new ArrayList<>();
        ListUtil.addAll(list2,"aaa","bbb","ccc","ddd");
        System.out.println(list2);


        //泛型接口
        //在接口名后面加上泛型
        //1.实现类给出具体类型   2.实现类延续泛型，在创建对象时再确定
        MyArrayList2 list3 = new MyArrayList2();
        list3.add("aaa");

        MyArrayList3<String> list4 = new MyArrayList3<>();
        list4.add("zzz");



        //泛型不具备继承性，但数据具备继承性
        ArrayList<Ye> list5 = new ArrayList<>();
        ArrayList<Fu> list6 = new ArrayList<>();
        ArrayList<Zi> list7 = new ArrayList<>();

        //数据类型必须完全一致，使用了泛型，必须完全一致
        //method(list5);
        //method(list6);
        //method(list7);

        //数据具备继承性,再添加数据的时候有继承性
        list5.add(new Ye());
        list5.add(new Fu());
        list5.add(new Zi());


        //泛型的通配符
        //当想要操作的集合中，数据类型不确定但有继承关系的限定
        //? extends E 表示可以接收E类型或E的子类类型
        //? super E 表示可以接收E类型或E的父类类型
        method2(list5);
        method2(list6);
        method2(list7);



    }

    public static void method(ArrayList<Ye> list){

    }

    public static void method2(ArrayList<? extends Ye> list){

    }
}
class Ye{}
class Fu extends Ye{}
class Zi extends Fu{}
package com.llz.demo6jihe;

import java.util.ArrayList;

public class test51 {
    public static void main(String[] args) {
        //集合：长度可变，自动扩容
        //只能存引用类型或者基本数据对应的包装类
        //ArrayList类
        //泛型：限定集合中存储的数据的类型
        //ArrayList<String> list=new ArrayList<String>();


        //打印对象不是地址而是集合中存储的数据内容
        //打印时会用[]包裹数据
        ArrayList<String> list = new ArrayList<>();
        //System.out.println(list);//[]
        //成员方法 增删改查
        //增加
        list.add("aaa");//返回true,不管增加什么，都返回true
        list.add("bbb");
        list.add("ccc");
        list.add("ddd");
        System.out.println(list);

        //删除
        boolean result=list.remove("ccc");
        //当集合中没有这个元素时返回false
        boolean result2=list.remove("eee");
      //  System.out.println(result);
      //  System.out.println(result2);
        String str=list.remove(1);

        //改
        //String str2=list.set(1,"ccc");
        //System.out.println(str2);

        //查询元素
      //  String str2=list.get(1);
      //  System.out.println(str2);

        //长度
        //遍历
        for (int i = 0; i < list.size(); i++) {
            String str1=list.get(i);
            System.out.println(str1);
        }
    }
}

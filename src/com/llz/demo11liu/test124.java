package com.llz.demo11liu;

import java.util.ArrayList;
import java.util.Collections;

public class test124 {
    public static void main(String[] args) {
        //Stream流

        /*添加元素
        * 要求1：把所有张姓，添加到新的集合中
        * 要求二：把张姓的名字为三个字的添加到新的集合中去
        * 要求三：打印集合
        * */
        ArrayList<String> list = new ArrayList<>();
        Collections.addAll(list,"张无忌","周芷若","赵明","张强","张三丰");



        list.stream().filter(name->name.startsWith("张")).filter(name->name.length()==3).forEach(name-> System.out.println(name));



    /*    //1.把所有张姓添加到新集合中
        ArrayList<String> list1 = new ArrayList<>();
        for (String s : list) {
            //也可以用startsWith
            String name=s.substring(0,1);
            if(name.equals("张")){
                list1.add(s);
            }
        }

        //2.把三个字的张姓添加到新集合
        ArrayList<String> list2 = new ArrayList<>();
        for (String s : list1) {
            if(s.length()==3){
                list2.add(s);
            }
        }

        //3.遍历打印
        for (String s : list2) {
            System.out.println(s);
        }
*/
    }
}

package com.llz.demo11liu;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.stream.Collectors;
import java.util.stream.Stream;

public class test130 {
    public static void main(String[] args) {
        //有两个集合
        //第一个集合存储6位男演员的名字和年龄   第二个集合存储6位女演员的名字和年龄  姓名和年龄用逗号隔开
        //要求：1.男演员只要名字为三个字的前两人
        //2.女演员只要姓杨的，并且不要第一个
        //3.把过滤后的合并在一起
        //4.将上一步的演员信息封装成Actor对象
        //5.将所有演员对象都保存到list集合中

        //1.先创建两个集合
        ArrayList<String> manList = new ArrayList<>();
        ArrayList<String> womanList = new ArrayList<>();
        //2.添加元素
        Collections.addAll(manList,"蔡坤坤,24","叶鼾咸,23","刘不甜,22","吴签,24","谷甲,30","肖梁梁,27");
        Collections.addAll(womanList,"赵小颖,35","杨颖,36","高元元,43","张天天,31","刘诗,35","杨小蜜,33");
        //3.过滤
        Stream<String> stream1 = manList.stream().filter(s -> s.split(",")[0].length() == 3).limit(2);
        Stream<String> stream2 = womanList.stream().filter(s -> s.split(",")[0].startsWith("杨")).skip(1);
        //4.合并并封装并且都存入list集合中
        List<Actor> list = Stream.concat(stream1, stream2)
                .map(s -> new Actor(s.split(",")[0], Integer.parseInt(s.split(",")[1])))
                .collect(Collectors.toList());

        System.out.println(list);

    }
}

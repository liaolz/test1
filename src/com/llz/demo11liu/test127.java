package com.llz.demo11liu;

import java.util.*;
import java.util.function.Function;
import java.util.function.IntFunction;
import java.util.stream.Collectors;

public class test127 {
    public static void main(String[] args) {
        //Stream流的终结方法
        ArrayList<String> list = new ArrayList<>();
        Collections.addAll(list,"张三","李四","王五","赵六","aaa","bbb","ccc","ddd");

        //遍历
        //forEach方法的返回值是void,不能再调用流里面的其他方法
        //list.stream().forEach(s->System.out.println(s));

        //System.out.println(list.stream().count());

        //IntFunction的泛型：具体类型的数组
        //apply的形参：流中数据的个数，要跟数组的长度保持一致
        //apply的返回值：具体类型的数组
        //方法体：就是创建数组

        //toArray方法的形参就是创建了一个指定类型的数组
        //toArray方法的底层：会依次得到流里面的每一个数据，并把数据放到数组中
        //toArray方法的返回值：一个装着流里面数据的数组
        /*String[] arr = list.stream().toArray(new IntFunction<String[]>() {
            @Override
            public String[] apply(int value) {
                return new String[value];
            }
        });
        System.out.println(Arrays.toString(arr));*/

        String[] arr = list.stream().toArray(value -> new String[value]);
        System.out.println(Arrays.toString(arr));

        //收集到集合中，List,Set,Map
        ArrayList<String> list1 = new ArrayList<>();
        Collections.addAll(list1,"张无忌-男-15","周芷若-女-14","赵敏-女-13","张强-男-20",
                "张三丰-男-100","张翠山-男-40","张良-男-35","王二麻子-男-37","谢广坤-男-41");

        //收集到List集合中
        //要求：把所有男性收集
        List<String> newList = list1.stream().filter(s -> "男".equals(s.split("-")[1])).collect(Collectors.toList());
        System.out.println(newList);

        //收集到Set集合中
        Set<String> newSet = list1.stream().filter(s -> "男".equals(s.split("-")[1])).collect(Collectors.toSet());
        System.out.println(newSet);

        //收集到Set集合会进行去重，而Liat集合不会


        //收集到Map系列集合
        //注意：收集到Map集合中的时候，键不能够重复，否则就会报错
        //把所有男性收集起来，规定 键：姓名 值：年龄
        Map<String, Integer> newMap = list1.stream()
                .filter(s -> "男".equals(s.split("-")[1]))
                /*
                toMap:参数一表示键的生成规则
                      参数二：表示值的生成规则

                参数一：
                      Function泛型一：表示流中的每一个数据类型
                              泛型二：表示Map集合中键的数据类型

                      方法apply形参：依次表示流流里面的每一个数据
                              方法体：生成键的代码
                               返回值已经生成的键

                  参数二：
                           Function泛型一：表示流中的每一个数据类型
                                   泛型二：表示Map集合中键的数据类型

                          方法apply形参：依次表示流流里面的每一个数据
                                 方法体：生成值的代码
                                 返回值已经生成的值

                */
                .collect(Collectors.toMap(new Function<String, String>() {
                                              @Override
                                              public String apply(String s) {
                                                  return s.split("-")[0];
                                              }
                                          },
                        new Function<String, Integer>() {
                            @Override
                            public Integer apply(String s) {
                                return Integer.parseInt(s.split("-")[2]);
                            }
                        }));
                list1.stream()
                        .filter(s -> "男".equals(s.split("-")[1]))
                        .collect(Collectors.toMap(
                                s->s.split("-")[1],
                                s-> Integer.parseInt(s.split("-")[2])));
    }
}

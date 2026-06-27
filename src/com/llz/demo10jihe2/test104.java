package com.llz.demo10jihe2;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.function.Consumer;

public class test104 {
    public static void main(String[] args) {
        //集合进阶
        //两类集合：collection（单列集合）、map（双列集合）
        //单列集合：每次添加都是添加一个数据
        //双列集合：每次添加都是添加一个键值对，添加一对数据

        //collection:list（有序、可重复、有索引）、set（无序、不可重复、无索引）   这些都是接口
        //ArrayList LinkedList     HashSet(->LinkedHashSet继承于HashSet) TreeSet 这些都是实现类
        //有序：存和取的顺序是一致的   无序：存和取的顺序不一致
        //可重复：可以添加重复的元素
        //有索引：可以通过索引获取元素

        //collection:单列集合的祖宗接口,是一个接口,不能直接创建对象，只能创建它的实现类对象
        Collection<String> coll = new ArrayList<>();
        coll.add("aaa");//返回值是boolean类型  分可重复和不可重复
        coll.add("bbb");
        coll.add("ccc");
        System.out.println(coll);

        //contains:底层依赖equals方法，如果集合中存储的是自定义对象，也想通过contains方法比较，要重写方法比较内容
        boolean b = coll.contains("ccc");


        //遍历方式：迭代器遍历   增强for  Lambda遍历

        //迭代器：不依赖索引  Iterator类
        //创建迭代器对象，默认指针指向第一个元素
        //hasNext():判断当前索引是否含有元素
        //next()：获取当前索引的元素，并往后移一位
        Iterator<String> it = coll.iterator();
        while (it.hasNext()) {
            String s = it.next();
            System.out.println(s);
        }
        //迭代器遍历结束后，指针还是指向最后一个元素，不会复位，再次遍历要再次创建迭代器对象
        //循环中只能有一个next方法
        //迭代器遍历时，不能使用集合的方法惊醒增加或者删除
        //如果要删除要用迭代器的remove方法


        //增强for遍历：所有的单列集合和数组才可以使用
        //s就是一个临时变量，表示集合遍历过程中的每一个元素
        for (String s : coll) {
            System.out.println(s);
        }
        //修改增强for中的临时变量，不会改变集合中的数据


        //Lambda表达式遍历
        //forEach方法：方法的底层也遍历了集合，依次得到每一个元素，把得到的元素传递给accept方法
        //s表示集合中的每一个数据
        coll.forEach(new Consumer<String>() {
                @Override
                public void accept(String s) {
                    System.out.println(s);
                }
        });

        coll.forEach(s -> System.out.println(s));

    }
}

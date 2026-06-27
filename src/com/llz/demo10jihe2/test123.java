package com.llz.demo10jihe2;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;

public class test123 {
    public static void main(String[] args) {
        //创建不可变集合
        //不可以修改集合的长度，元素
        //当不想让集合被修改时
        //用静态of方法创建

        //不可变集合一旦创建完毕，就无法进行修改，只可以进行查询操作
        List<String> list = List.of("zhangsan","lisi","wangwu","zhaoliu");
        System.out.println(list);

        //当创建一个不可变集合Set时，里面的参数一定要保证唯一
        Set<String> set = Set.of("zhangsan", "lisi", "wangwu", "zhaoliu");
        for (String s : set) {
            System.out.println(s);
        }

        //1.键不能重复
        //2.Map里面的参数是有限的，最多存10个键值对，20个参数
        //想要传递多个键值对对象，就会用到两个可变参数，但是会报错
        //3.想要传递多个键值对对象：在map接口中有一个方法
        Map<String, String> map = Map.of("zhangsan", "南京", "lisi", "北京", "wangwu", "上海", "zaholiu", "广州");
        Set<String> key = map.keySet();
        for (String s : key) {
            System.out.println(s+":"+map.get(s));
        }
        
        //1.先创建一个map集合
        HashMap<String,String> hm = new HashMap<>();
        hm.put("张三","南京");
        hm.put("李四","北京");
        hm.put("王五","上海");
        hm.put("赵六","南京");
        hm.put("孙七","深圳");
        hm.put("周八","杭州");
        hm.put("吴九","长沙");
        hm.put("郑十","苏州");
        hm.put("刘一","嘉兴");
        hm.put("陈二","西安");
        hm.put("aaa","111");
        
        //2.利用上面的数据创建一个不可变集合
        //获取到所有键值对对象,Entry对象
        Set<Map.Entry<String, String>> entries = hm.entrySet();
        //把entries变成数组
        //toArray方法：底层会比较集合和数组的长度
        //集合的长度>数组的长度：数组会根据实际情况创建
        //集合的长度<数组的长度，会直接用数组的长度
        Map.Entry[] arr = entries.toArray(new Map.Entry[0]);
        /*  先创建一个Entry类型的数组
        Map.Entry[] arr1 = new Map.Entry[0];
        //再把entries变成一个arr1类型的数组
        Map.Entry[] arr2 = entries.toArray(arr1);*/

        //不可变的集合
        Map map1 = Map.ofEntries(arr);

        //结合上面的所有代码
        Map<Object, Object> map2 = Map.ofEntries(hm.entrySet().toArray(new Map.Entry[0]));

        //java写的方法
        Map<String, String> map3 = Map.copyOf(hm);


    }
}

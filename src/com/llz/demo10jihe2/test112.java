package com.llz.demo10jihe2;

import java.util.HashMap;
import java.util.Map;
import java.util.Set;
import java.util.function.BiConsumer;

public class test112 {
    public static void main(String[] args) {
        //双列集合  map系列
        //每次添加一对数据  键值对，键值对对象，Entry对象
        //键不能重复，值可以重复，键和值是一一对应的
        //Map接口(顶层接口)   HashMap->LinkedHashMap  TreeMap

        //创建集合
        Map<String, String> map = new HashMap<>();

        //添加
        //put方法的细节：添加/覆盖
        //在添加数据的时候，如果键不存在，那么直接把键值对对象添加到集合中，方法返回null
        //在添加数据的时候如果键存在，那么会把原有的键值对对象覆盖，并把被覆盖的值进行返回
        map.put("郭靖", "黄蓉");
        map.put("韦小宝", "沐剑屏");
        map.put("尹志平", "小龙女");

        //String value=map.put("韦小宝","双二");
        //System.out.println(value);//沐剑屏

        //根据键删除整个键值对对象，返回被删除的值
        //String result = map.remove("郭靖");
        //System.out.println(result);//黄蓉

        boolean keyResult = map.containsKey("郭靖");
        //System.out.println(keyResult);

        boolean valueResult = map.containsValue("小龙女");
        //System.out.println(valueResult);

        //System.out.println(map);


        //map集合的遍历方式:1.键找值  2.键值对  3.lambda表达式

        //1.键找值
        //先获取所有的键，把这些键放到单列集合
        Set<String> keys = map.keySet();
        //便利单列集合，得到每一个键
        for (String key : keys) {
            //System.out.println(key);
            //利用map集合中的键获取对应的值
            String value = map.get(key);
            System.out.println(key + " = " + value);
        }
//        Iterator<String> it = keys.iterator();
//        while (it.hasNext()) {
//            String key = it.next();
//            String value = map.get(key);
//            System.out.println(key + " = " + value);
//        }
//        keys.forEach(s -> {
//                    String value = map.get(s);
//                    System.out.println(s + " = " + value);
//                }
//        );

        //2.键值对
        Map<String, String> map2 = new HashMap<>();
        map2.put("标枪选手","马超");
        map2.put("人物挂件","明世隐");
        map2.put("御龙骑士","尹志平");

        //通过键值对对象进行便利
        //1.先通过一个方法获取所有的键值对对象，方法会返回一个Set集合
        //entrySet的泛型时Entry对象，Entry对象的泛型是键和值的类型
        //Map.Entry是指Entry是Map类的一个内部接口
        Set<Map.Entry<String, String>> entries = map2.entrySet();
        //2.遍历entries这个集合，去得到里面的每一个键值对对象
        for (Map.Entry<String, String> entry : entries) {
            //3.利用entry调用get方法获取每一个键和值
            String key = entry.getKey();
            String value = entry.getValue();
            System.out.println(key + " = " + value);
        }

        //3.Lambda表达式遍历
        //底层就是利用第二种方式便利，得到每一个键值对对象
        Map<String, String> map3 = new HashMap<>();
        map3.put("鲁迅","这句话是我说的");
        map3.put("曹操","不可能绝对不可能");
        map3.put("刘备","接着奏乐接着舞");
        map3.put("柯镇恶","看我眼色行事");

        map3.forEach(new BiConsumer<String, String>() {
            @Override
            public void accept(String key, String value) {
                System.out.println(key + " = " + value);
            }
        });


    }
}

package com.llz.demo10jihe2;

import java.util.*;

public class test114 {
    public static void main(String[] args) {
        //80个学生，在四个景点中选择一个景点，统计最多的景点

        //1.先投票
        //定义一个数组，表示景点
        String[] arr={"A","B","C","D"};
        //利用随机数模拟80个学生投票，并且把投票结果统计
        ArrayList<String> list=new ArrayList<>();
        Random r=new Random();
        for (int i = 0; i < 80; i++) {
            int index=r.nextInt(arr.length);
            list.add(arr[index]);
        }

        //2.统计票数，统计的东西较多，不方便使用计数器原理
        //可以利用map集合，利用集合统计
        HashMap<String,Integer> map=new HashMap<>();
        //遍历list集合，获取票数
        for (String name : list) {
            //判断当前景点在map集合中是否已经存在
            if(map.containsKey(name)){
                //存在
                //先获取当前景点已经的票数,然后加一
                map.put(name,map.get(name)+1);
            }else{
                map.put(name,1);
            }
        }

        System.out.println(map);

        //3.获取最大票数
        int max=0;
        for (String name : map.keySet()) {
            if(map.get(name)>max){
                max=map.get(name);
            }
        }

        //4.判断哪个景点的票数和最大值一样，打印
        Set<Map.Entry<String, Integer>> entries = map.entrySet();
        for (Map.Entry<String, Integer> entry : entries) {
            int count=entry.getValue();
            if(count==max){
                System.out.println(entry.getKey());
            }
        }

    }
}

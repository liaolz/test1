package com.llz.demo10jihe2;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;

public class test119 {
    public static void main(String[] args) {
        //Collections工具类
        ArrayList<String> list = new ArrayList<>();

        Collections.addAll(list,"abc","bcd","qewr","df","ahdf","jiuy","lldjxz");
        //System.out.println(list);

        Collections.shuffle(list);

        //System.out.println(list);

        //默认规则：需要重写Comparable接口comparable方法
        //如果是自定义对象，需要自己指定
        Collections.sort(list);

        Collections.sort(list,new Comparator<String>() {
            @Override
            public int compare(String o1, String o2) {
                return o1.compareTo(o2);
            }
        });

        //需要元素有序
        int abc = Collections.binarySearch(list, "abc");

        ArrayList<String> list2 = new ArrayList<>();
        Collections.addAll(list2,"adj","sjia","hu","ijuscb");
        //将liat2拷贝到list中，需要注意list2的长度不能超过list
        //Collections.copy(list,list2);

        //将集合中的元素都修改为指定的元素
        //Collections.fill(list2, "adj");

        //自己指定规则，求出最大值和最小值
        System.out.println(Collections.max(list2,new Comparator<String>() {
            @Override
            public int compare(String o1, String o2) {
                return o1.length()-o2.length();
            }
        }));

    }
}

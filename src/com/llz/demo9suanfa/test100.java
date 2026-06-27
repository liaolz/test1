package com.llz.demo9suanfa;

import java.util.Arrays;
import java.util.Comparator;

public class test100 {
    public static void main(String[] args) {
        //定义一个数组并存储女朋友对象，利用Arrays中sort方法排序
        //属性有姓名、年龄、身高
        //按年龄大小排序，年龄一样就按照身高排序，身高一样就按照姓名字母排序
        String a = "abc";
        String b = "abe";
        //System.out.println(a.compareTo(b));//compareTo方法比较字符串的大小，返回值是int类型

        //1.创建对象
        GirlFriend gf1 = new GirlFriend("xiaoshishi", 18, 1.67);
        GirlFriend gf2 = new GirlFriend("xiaodandan", 19, 1.72);
        GirlFriend gf3 = new GirlFriend("xiaohuihui", 19, 1.78);
        GirlFriend gf4 = new GirlFriend("abc", 19, 1.78);

        //2.定义数组存储对象
        GirlFriend[] arr = {gf1, gf2, gf3, gf4};

        //3.排序
        Arrays.sort(arr, new Comparator<GirlFriend>() {
            @Override
            public int compare(GirlFriend o1, GirlFriend o2) {
//                //按年龄大小排序，年龄一样就按照身高排序，身高一样就按照姓名字母排序
//                int temp=o1.getAge()-o2.getAge();
//                if(temp==0){
//                    temp= (int) (o1.getHeight()-o2.getHeight());
//                    if(temp==0){
//                        temp=o1.getName().compareTo(o2.getName());
//                    }
//                }
                double temp = o1.getAge() - o2.getAge();
                temp = temp == 0 ? o1.getHeight() - o2.getHeight() : temp;
                temp = temp == 0 ? o1.getName().compareTo(o2.getName()) : temp;

                //temp=0.1时强转会变成0，就会有问题

                if (temp > 0) {
                    return 1;
                } else if (temp < 0) {
                    return -1;
                } else {
                    return 0;
                }
            }
        });

        //Lambda表达式
        Arrays.sort(arr, (o1, o2) -> {
            double temp = o1.getAge() - o2.getAge();
            temp = temp == 0 ? o1.getHeight() - o2.getHeight() : temp;
            temp = temp == 0 ? o1.getName().compareTo(o2.getName()) : temp;

            //temp=0.1时强转会变成0，就会有问题

            if (temp > 0) {
                return 1;
            } else if (temp < 0) {
                return -1;
            } else {
                return 0;
            }
        });


        //打印
        for (int i = 0; i < arr.length; i++) {
            System.out.println(arr[i].getName() + " " + arr[i].getAge() + " " + arr[i].getHeight());
        }


    }
}

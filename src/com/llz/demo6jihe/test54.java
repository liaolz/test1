package com.llz.demo6jihe;

import java.util.ArrayList;

public class test54 {
    public static void main(String[] args) {
        //创建集合
        ArrayList<User> list = new ArrayList<>();

        //添加对象信息
        User u1 = new User("01", "zhangsan", "123456");
        User u2 = new User("02", "lisi", "1234567");
        User u3 = new User("03", "wangwu", "12345678");

        list.add(u1);
        list.add(u2);
        list.add(u3);

        //判断
        boolean flag = contains("05", list);
        System.out.println(flag);

        int index = getIndex("05", list);
        System.out.println(index);
    }

    public static boolean contains(String id, ArrayList<User> list) {
      /*  for (int i = 0; i < list.size(); i++) {
            if (id.equals(list.get(i).getId())) {
                return true;
            }
        }
        return false;
        */
        //与第二个要求合并
        return getIndex(id, list) >= 0;
    }

    //另一种要求，得到索引
    public static int getIndex(String id, ArrayList<User> list) {
        for (int i = 0; i < list.size(); i++) {
            if (id.equals(list.get(i).getId())) {
                return i;
            }
        }
        return -1;
    }
}

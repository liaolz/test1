package com.llz.demo7duixiang2;

import java.util.ArrayList;

public class StudentUtil {
    private StudentUtil() {}

    //定义方法求年龄最大学生
    public static int getMaxAge(ArrayList<Student01> students) {
        int maxAge=students.get(0).getAge();
        for (int i = 1; i < students.size(); i++) {
            int tempAge=students.get(i).getAge();
            if (tempAge > maxAge) {
                maxAge=tempAge;
            }
        }
        return maxAge;
    }
}

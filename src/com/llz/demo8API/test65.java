package com.llz.demo8API;

import java.util.Objects;

public class test65 {
    public static void main(String[] args) {
        Student s1 = new Student("zhangsan", 22);
        Student s2 = new Student("zhangsan", 22);
        Student s3=new Student();
        Student s4=null;

        boolean b = s1.equals(s2);
       // System.out.println(b);

        //底层调用了Student的equals方法，没重写就比较地址，重写了比较内容
        boolean result = Objects.equals(s1, s2);
        System.out.println(result);

        System.out.println(Objects.isNull(s4));//true
        System.out.println(Objects.isNull(s3));//false
        System.out.println(Objects.nonNull(s4));//false
    }
}

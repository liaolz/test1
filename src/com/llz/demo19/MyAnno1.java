package com.llz.demo19;

public @interface MyAnno1 {
    public int value() default 0;//默认赋值可以不用写

    //value比较特殊，只有value时可以不用写value=1,直接写1
    //有其他时，必须要写上

    //public String name() default "aaa";


}

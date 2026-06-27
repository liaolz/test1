package com.llz.demo8API;

import java.math.BigDecimal;
import java.math.RoundingMode;

public class test67 {
    public static void main(String[] args) {
        //会有不可预知结果
        BigDecimal bd1=new BigDecimal(0.01);
       // System.out.println(bd1);//0.01000000000000000020816681711721685132943093776702880859375

        BigDecimal bd2=new BigDecimal("3");
        //精确
        System.out.println(bd2);

        BigDecimal bd3=BigDecimal.valueOf(10);

        BigDecimal bd4=bd3.divide(bd2,2, RoundingMode.HALF_UP);
        System.out.println(bd4);

    }
}

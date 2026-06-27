package com.llz.demo1xunhuan;

import java.util.*;

public class test01 {
    public static void main(String[] args) {
        int[]arr1={1,2,3,4,5};
        int[]arr2=new int [arr1.length];
        for(int i=0;i<arr1.length;i++){
            arr2[i]=arr1[arr1.length-1-i];
        }
        for(int i=0;i<arr2.length;i++){
            arr1[i]=arr2[i];
        }
        System.out.println(Arrays.toString(arr1));
        
    }
}

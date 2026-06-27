package com.llz.demo1xunhuan;

import java.util.Scanner;

public class test03 {
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        System.out.println("please enter the price");
        double price=sc.nextInt();
        System.out.println("please enter the score");
        int score=sc.nextInt();
        if(score>=1&&score<=3){
            if(score==1){
                System.out.println("price"+ (price*0.9));
            }else{
                if(score==2){
                    System.out.println("price"+ (price*0.8));
                }else {
                    System.out.println("price"+ (price*0.7));
                }
            }
        }else{
            System.out.println("shurucuowu");
        }
    }
}

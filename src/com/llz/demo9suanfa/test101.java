package com.llz.demo9suanfa;

public class test101 {
    public static void main(String[] args) {
        //不死神兔：兔子从第三个月起每个月都生一对兔子，兔子都不死，斐波拉契数列

        //1.利用循环
        //1.先创建长度为12的数组
        int[] arr1=new int[12];
        //2.手动给0索引和1索引赋值
        arr1[0]=1;
        arr1[1]=1;
        //3.利用循环给剩余数据赋值
        for (int i = 2; i < arr1.length; i++) {
            arr1[i]=arr1[i-1]+arr1[i-2];
        }
        //4.打印
        for (int i = 0; i < arr1.length; i++) {
            System.out.print(arr1[i]+" ");
        }
        System.out.println();

        //2.利用递归
        System.out.println(getSum(12));

    }

    //Fn(12)=Fn(11)+Fn(10)
    //Fn(11)=Fn(10)+Fn(9)
    //...
    //Fn(2)=1  Fn(1)=1
    public static int getSum(int month){
        if(month==1||month==2){
            return 1;
        }else{
            return getSum(month-1)+getSum(month-2);
        }
    }
}

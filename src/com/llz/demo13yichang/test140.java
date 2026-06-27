package com.llz.demo13yichang;

public class test140 {
    public static void main(String[] args) {
        //3.抛出异常  throws  throw
        //throws:写在方法定义处，表示声明一个异常，告诉调用者，使用本方法可能有哪些异常        编译时异常必须要写   运行时异常可以不写
        //throw:写在方法内，结束方法，手动抛出异常对象，交给调用者，方法下面的代码不再执行

        //定义一个方法求数组的最大值
        int[] arr={1,2,3,4,5};
        int max = 0;
        try {
            max = getMax(arr);
        } catch (NullPointerException e) {
            System.out.println("空指针异常");
        } catch (ArrayIndexOutOfBoundsException e) {
            System.out.println("索引越界异常");
        }
        System.out.println(max);


    }

    //运行时异常可以不用写
    public static int getMax(int[] arr)/*throws NullPointerException,ArrayIndexOutOfBoundsException*/{
        if(arr==null){
            //手动创建一个异常对象，并把这个异常交给方法的调用者
            //此时方法就会结束，下面的代码就不会再执行了
            throw new NullPointerException();
        }
        if(arr.length==0){
            throw new ArrayIndexOutOfBoundsException();
        }
        System.out.println("是否执行");
        int max = arr[0];
        for(int i=1;i<arr.length;i++){
            if(arr[i]>max){
                max = arr[i];
            }
        }
        return max;
    }
}

package com.llz.demo3fangfa;

public class test25 {
    public static void main(String[] args) {
        //二维数组
        //初始化   静态：
        int[][] arr1 = {{11, 22}, {33, 44}};
        int[][] arr2 = new int[][]{{1, 2, 3}, {5, 6, 7, 8, 9}};

        //建议用这种方法定义，把每一个一维数组单独一行
        //要用逗号隔开
        int[][] arr3 = {
                {1, 2, 3},
                {5, 6, 7, 8, 9},
        };
        //  System.out.println(arr3[0]);//表示获取二维数组中的第一个一维数组
        System.out.println(arr3[1][3]);


        //二维数组遍历
        //外循环：遍历二维数组，得到每一个一维数组
        for (int i = 0; i < arr3.length; i++) {
            //内循环：遍历一维数组得到里面的每一个元素
            for (int j = 0; j < arr3[i].length; j++) {
                System.out.print(arr3[i][j] + "  ");
            }
            System.out.println("");
        }

        //动态：
        int[][] arr4 = new int[3][5];  //3:表示二维数组的长度是3，可以装三个一维数组
        //5：表示每一个一维数组的长度是5
        arr4[0][0] = 10;
        for (int i = 0; i < arr4.length; i++) {
            for (int j = 0; j < arr4[i].length; j++) {
                System.out.print(arr4[i][j] + "  ");
            }
            System.out.println("");
        }
    }
}

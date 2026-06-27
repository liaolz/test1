package com.llz.demo15IO;

import java.io.*;
import java.util.ArrayList;
import java.util.Arrays;

public class test178 {
    public static void main(String[] args) throws IOException {
        //在txt文件中有学生信息，每个学生信息占一行，要求：每次被点到的学生，再次被点到的概率在原先的基础上降低一半
        //比如：80个学生，点名5次每次都点到a
        /*
         *    第一次每人的概率：1.25%
         *    第二次a的概率：0.625       其他学生的概率：1.2579%
         *    第三次a的概率：0.3125%     其他学生的概率：1.261867%
         *    第四次a的概率：0.15625%    其他学生的概率：1.2638449%
         *    第五次a的概率：0.078125%   其他学生的概率：1.26483386%
         * */
        //带权重的随机
        //权重：可以理解为每个数据的权重占比范围：第一次的时候：第一个人是：0~0.0125 第二个人：0.0125~0.025...

        //1.先把数据读取出来,并读取到集合中
        ArrayList<Student2> list = new ArrayList<>();
        BufferedReader br = new BufferedReader(new FileReader("src\\com\\llz\\demo15IO\\name.txt"));
        String line;
        while ((line = br.readLine()) != null) {
            String[] arr = line.split("-");
            Student2 stu = new Student2(arr[0], arr[1], Integer.parseInt(arr[2]), Double.parseDouble(arr[3]));
            list.add(stu);
        }
        br.close();

        //2.计算出权重总合
        double weight = 0;
        for (Student2 stu : list) {
            weight += stu.getWeight();
        }


        //3.计算出每一个人的权重占比
        double[] arr = new double[list.size()];
        int i = 0;
        for (Student2 stu : list) {
            arr[i] = stu.getWeight() / weight;
            i++;
        }

        //4.计算出每一个人权重占比范围
        for (int j = 1; j < arr.length; j++) {
            arr[j] = arr[j - 1] + arr[j];
        }

        //5.随机抽取
        //获取一个0.0~1.0之间的随机数
        double number = Math.random();
        //判断number在数组中的位置
        //二分查找
        //方法返回： -插入点-1
        int result = -Arrays.binarySearch(arr, number) - 1;
        Student2 stu=list.get(result);
        System.out.println(stu);

        //6.修改当前学生的权重
        double w = stu.getWeight();
        stu.setWeight(w/2);

        //7.把修改完的数据写回到原文件
        BufferedWriter bw=new BufferedWriter(new FileWriter("src\\com\\llz\\demo15IO\\name.txt"));
        for (Student2 s : list) {
            bw.write(s.toString());
            bw.newLine();
        }
        bw.close();

    }
}

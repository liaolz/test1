package com.llz.demo15IO;

import java.io.*;
import java.util.ArrayList;
import java.util.Scanner;

public class test179 {
    public static void main(String[] args) throws IOException {
        //登陆案例：将正确的名字和密码保存在文件中，让用户键盘录入

        //1.先将正确的数据读取
        ArrayList<User> list = new ArrayList<>();
        BufferedReader br = new BufferedReader(new FileReader("src\\com\\llz\\demo15IO\\userinfo.txt"));
        String line;
        while ((line = br.readLine()) != null) {
            String[] arr = line.split("&");
            User user = new User(arr[0].split("=")[1], arr[1].split("=")[1]);
            list.add(user);
        }
        br.close();

        //2.用户输入
        System.out.println("请输入用户名:");
        Scanner sc = new Scanner(System.in);
        String userName = sc.nextLine();
        System.out.println("请输入用户密码:");
        String password = sc.nextLine();

        //3.判断
        boolean flag = true;
        for (User user : list) {
            if (userName.equals(user.getName()) && password.equals(user.getPassword())) {
                System.out.println("登陆成功");
                flag = false;
                break;
            }
        }
        if (flag) {
            System.out.println("登陆失败");
        }


         //在上面基础下，再添加连续输错三次，自动锁账户

//        BufferedReader br = new BufferedReader(new FileReader("src\\com\\llz\\demo15IO\\userinfo.txt"));
//        String line = br.readLine();
//        String[] arr = line.split("&");
//        String rightName = arr[0].split("=")[1];
//        String rightPassword = arr[1].split("=")[1];
//        //表示用户连续输错的次数
//        int count = Integer.parseInt(arr[2].split("=")[1]);
//
//        //2.用户输入
//        System.out.println("请输入用户名:");
//        Scanner sc = new Scanner(System.in);
//        String userName = sc.nextLine();
//        System.out.println("请输入用户密码:");
//        String password = sc.nextLine();
//
//        if (userName.equals(rightName) && password.equals(rightPassword) && count < 3) {
//            System.out.println();
//            writeInfo("userName="+rightName+"password="+rightPassword+"count=0");
//        }else{
//            count++;
//            if(count<3){
//                System.out.println();
//            }else{
//                System.out.println();
//            }
//            writeInfo("userName="+rightName+"password="+rightPassword+"count="+count);
//        }


    }

    private static void writeInfo(String s) throws IOException {
        BufferedWriter bw = new BufferedWriter(new FileWriter(""));
        bw.write(s);
        bw.close();
    }
}

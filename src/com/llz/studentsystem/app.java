package com.llz.studentsystem;

import java.util.ArrayList;
import java.util.Random;
import java.util.Scanner;

public class app {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        ArrayList<User> users=new ArrayList<>();
        while (true) {
            System.out.println("欢迎来到学生管理系统");
            System.out.println("请选择操作1登录 2注册 3忘记密码");
            String choose=sc.next();
            switch (choose) {
                case "1" -> login(users);
                case "2" -> register(users);
                case "3" ->forgetPassword(users);
                case "4" -> {
                    System.out.println("谢谢使用");
                    System.exit(0);
                }
                default -> System.out.println("没有这个选项");
            }
        }
    }


    //登录
    public static void login(ArrayList<User> users) {
        Scanner sc=new Scanner(System.in);
        for (int i = 0; i <3; i++) {
            System.out.println("请输入用户名");
            String username=sc.next();
            for (int j = 0; j < users.size(); j++) {
                //先判断用户名
                //这里也可以用contains方法
                if(!(users.get(i).getUserName().equals(username))) {
                    System.out.println("用户名未注册，请先注册");
                    break;
                }
            }
            while (true) {
                String rightcode= getCode();
                System.out.println("当前验证码是："+rightcode);
                System.out.println("请输入验证码");
                String code=sc.next();
                if(rightcode.equals(code)) {
                    System.out.println("验证码正确");
                    break;
                }else{
                    System.out.println("验证码错误，请重新输入");
                    continue;
                }
            }/*
            for (int j=0; j < 3; j++) {
                for (int i = 0; i < users.size(); i++) {
                    if(users.get(i).getUserName().equals(username)) {
                        System.out.println("请输入密码");
                        String password=sc.next();
                        if(users.get(i).getPassword().equals(password)) {
                        ""
                        }
                        else {
                            System.out.println("密码错误，请重新输入");
                            continue;
                        }
                    }
                }
            }*/
            System.out.println("请输入用户密码");
            String password=sc.next();
            //方法验证
            //封装的应用：当要验证多个数据时，可以把它们封装到一个对象中
            User userInfo= new User(username,password,null,null);
            if(checkUserInfo(userInfo,users)) {
                System.out.println("登录成功,欢迎您");
                //创建对象调用方法，启动学生管理系统
                StudentSystem studentSystem=new StudentSystem();
                studentSystem.startStudentSystem();
                break;
            }else{
                System.out.println("登陆失败，用户名或密码错误");
                if(i==2){
                    System.out.println("当前账户被锁定，请联系客服");
                    return;
                }else{
                    System.out.println("用户名或密码错误，您还剩"+(2-i)+"次机会");
                }
            }
        }
    }
    //注册
    public static void register(ArrayList<User> users){
        Scanner sc=new Scanner(System.in);
        User user=new User();
        //先验证格式，在验证是否唯一
        //数据存在在数据库中，要验证要联网，而验证格式不需要
        while (true) {
            System.out.println("请输入用户名");
            String userName = sc.next();
            if (!checkUsername(userName, users)) {
                System.out.println("用户名格式输入错误，请重新输入");
                continue;
            }
            boolean flag = contains(userName, users);
            if (flag) {
                System.out.println("用户名已存在，请重新输入");
            } else {
                user.setUserName(userName);
                break;
            }
        }
        //密码判定
        while (true) {
            System.out.println("请输入用户第一次密码");
            String password1 = sc.next();
            System.out.println("请输入用户第二次密码");
            String password2 = sc.next();
            if (getpassword(password1, password2)) {
                user.setPassword(password1);
                break;
            } else {
                System.out.println("两次密码不一致，请重新输入");
                continue;
            }
        }
        //身份证号码判断
        while (true) {
            System.out.println("请输入用户身份证号码");
            String personId = sc.next();
            if (checkPersonid(personId)) {
                user.setPersonId(personId);
                break;
            } else {
                System.out.println("身份证号码不符合要求，请重新输入");
                continue;
            }
        }
        //用户号码判断
        while (true) {
            System.out.println("请输入用户手机号");
            String phone = sc.next();
            if (checkPhonenumber(phone)) {
                user.setPhoneNumber(phone);
                users.add(user);
                break;
            } else {
                System.out.println("手机号码格式有问题，请重新输入");
                continue;
            }
        }

        System.out.println("注册成功");
    }
    //忘记密码
    public static void forgetPassword(ArrayList<User> users){
        Scanner sc=new Scanner(System.in);
            System.out.println("请输入用户名");
            String userName=sc.next();
            for (int i = 0; i < users.size(); i++) {
                //判断用户名是否存在
                if(!(users.get(i).getUserName().equals(userName))) {
                    System.out.println("该用户未注册");
                    return;
                }
            }
        System.out.println("请输入身份证号码");
        String personId=sc.next();
        System.out.println("请输入用户手机号");
        String phoneNumber=sc.next();
        int index=findIndex(userName,users);
        //取反提高代码可读性
        if(!(users.get(index).getPhoneNumber().equals(phoneNumber)&&users.get(index).getPersonId().equalsIgnoreCase(personId))) {
            System.out.println("用户信息不一致，修改失败");
            return;
        }
        //开始修改
        while (true) {
            System.out.println("请输入新的密码");
            String password=sc.next();
            System.out.println("请再次输入密码");
            String againpassword=sc.next();
            if(againpassword.equals(password)) {
                users.get(index).setPassword(password);
                System.out.println("密码修改成功");
                break;
            }else{
                System.out.println("两次密码不一样，请重新输入");
                continue;
            }
        }
    }

    //获取索引
   public static int getIndex(String userName,ArrayList<User> users){
        for (int i = 0; i < users.size(); i++) {
            if (userName.equals(users.get(i).getUserName())) {
                return i;
            }
        }
        return -1;
    }
    //判断存在
    public static boolean contains(String userName,ArrayList<User> users){
        return getIndex(userName,users)>=0;
    }
    //判断用户名是否符合要求
    /*public static boolean right(char ch){
        char[] chars=new char[62];
        for (int i = 0; i < chars.length; i++) {
            if (i < 26) {
                chars[i] = (char) (65 + i);
            } else  if(i<52){
                chars[i] = (char) (97 + i - 26);
            }else{
                chars[i] = (char) (48 + i - 52);
            }
        }
        for (int i = 0; i < chars.length; i++) {
            if (chars[i] == ch) {
                return true;
            }
        }
        return false;
    }*/
    //判断用户名是否只有数字
    /*public static boolean haveword(char ch) {
        char[] chars = new char[52];
        for (int i = 0; i < chars.length; i++) {
            if (i < 26) {
                chars[i] = (char) (65 + i);
            } else {
                chars[i] = (char) (97 + i - 26);
            }
        }
        for (int i = 0; i < chars.length; i++) {
            if (chars[i] == ch) {
                return true;
            }
        }
        return false;
    }*/
    //验证用户名
    public static boolean checkUsername(String userName,ArrayList<User> users){
        int length=userName.length();
        //长度限制
        if(length<3||length>15){
            return false;
        }
        char[] chars=userName.toCharArray();
        //判断内容是否满足
        for (int i = 0; i < chars.length; i++) {
            if(!((chars[i]>='a')&&(chars[i]<='z'))||((chars[i]>='A')&&(chars[i]<='Z'))||((chars[i]>='0')&&(chars[i]<='9'))){
                return false;
            }
        }
        //判断是否是存数字
        //可以用计数原理
        int count=0;
        for (int i = 0; i < chars.length; i++) {
            if((chars[i]>='a')&&(chars[i]<='z')||((chars[i]>='A')&&(chars[i]<='Z'))){
                count++;
            }
        }
        return count>0;

    }
    //验证用户密码一致
    public static boolean getpassword(String password1,String password2){
        if(password1.equals(password2)){
            return true;
        }
       // System.out.println("用户密码不一致，请重新输入");
        return false;
    }
    //验证身份证号码
    public static boolean checkPersonid(String personId){
        //长度为18
        if(personId.length()!=18){
           // System.out.println("身份证号码长度错误，应为18位");
           return false;
        }
        //判断每一位
        char[] chars=new char[personId.length()];
        //得到每一位号码
        for (int i = 0; i < personId.length(); i++) {
            chars[i]=personId.charAt(i);
        }
        //判断第一位
        if(chars[0]=='0'){
           // System.out.println("身份证号码错误，第一位不能是0");
            return false;
        }
        for (int i = 0; i < chars.length-1; i++) {
            //判断每一位
            if (!(chars[i] >= '0' && chars[i] <= '9')) {
               // System.out.println("身份证号码输入错误");
                return false;
            }
        }
            //判断最后一位
            if(chars[17]=='x'||chars[17]=='X'||(chars[17]>='0' && chars[17]<='9')){
                return true;
            }else {
               // System.out.println("最后一位错误");
                return false;
            }
    }
    //验证手机号
    public static boolean checkPhonenumber(String phone){
        if(phone.length()!=11){
           // System.out.println("手机号码长度不满足要求");
           return false;
        }
        //获取每一位
        char[] chars=new char[phone.length()];
        for (int i = 0; i < phone.length(); i++) {
            chars[i]=phone.charAt(i);
        }
        //判断第一位
        if(chars[0]=='0'){
            //System.out.println("手机号第一位错误,不能为0");
           return false;
        }
        //判断每一位
        for (int i = 0; i < chars.length; i++) {
            if(!(chars[i]>='0'&&chars[i]<='9')){
               // System.out.println("手机号错误，只能为数字");
                return false;
            }
        }
        //满足要求
        return true;
    }
    //获取验证码
    public static String getCode(){
       /* Random r=new Random();
        //定义数组存大小写字母
        //也可以用集合
        char[] chars = new char[52];
        for (int i = 0; i < chars.length; i++) {
            if (i < 26) {
                chars[i] = (char) (65 + i);
            } else {
                chars[i] = (char) (97 + i - 26);
            }
        }
        String str="";
        for (int i = 0; i < 4; i++) {
            int index=r.nextInt(chars.length);
            char ch=chars[index];
            str+=ch;
        }
        int num=r.nextInt(10);
        str+=num;
        System.out.println("验证码是"+str);
        char[] ch=str.toCharArray();
        int index=r.nextInt(ch.length-1);
        char temp=ch[index];
        ch[index]=ch[ch.length-1];
        ch[ch.length-1]=temp;
        return new String(ch);*/
        ArrayList<Character> list=new ArrayList<>();
        Random r=new Random();
        //创建集合存储
        for (int i = 0; i < 26; i++) {
            list.add((char)('a'+i));
            list.add((char)('A'+i));
        }
        //随机抽取
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < 4; i++) {
            int index=r.nextInt(list.size());
            sb.append(list.get(index));
        }
        //添加数字
        int index= r.nextInt(10);
        sb.append(index);
        char[] chars=sb.toString().toCharArray();
        int randomIndex=r.nextInt(chars.length);
        char temp=chars[randomIndex];
        chars[randomIndex]=chars[chars.length-1];
        chars[chars.length-1]=temp;
        return new String(chars);
    }
    //验证用户密码和用户名
    public static boolean checkUserInfo(User user,ArrayList<User> users){
        for (int i = 0; i < users.size(); i++) {
                if(user.getUserName().equals(users.get(i).getUserName())&&user.getPassword().equals(users.get(i).getPassword())) {
                    //System.out.println("登录成功");
                    return true;
                }
        }
        return false;
    }
    //比较用户输入的手机号码和身份证号码是否相同
    public static int findIndex(String userName,ArrayList<User> users){
        for (int i = 0; i < users.size(); i++) {
            if(userName.equals(users.get(i).getUserName())) {
                return i;
            }
        }
        return -1;
    }
}

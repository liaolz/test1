package com.llz.demo4duixiang;

public class User {
    //标准的javaBean
    private String userName;
    private String passWord;
    private String email;
    private String gender;
    private int age;
    //快捷键 alt+inset

    //空参构造
    public User() {
    }


    //带参构造
    public User(String userName, String passWord, String email, String gender, int age) {
        this.userName = userName;
        this.passWord = passWord;
        this.email = email;
        this.gender = gender;
    }

    //所有变量的get和set方法
    public String getUserName() {
        return userName;
    }

    public void setUserName(String userName) {
        this.userName = userName;
    }

    public String getPassWord() {
        return passWord;
    }

    public void setPassWord(String passWord) {
        this.passWord = passWord;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public int getAge() {
        return age;
    }

    public void setAge(int age) {
        this.age = age;
    }
}

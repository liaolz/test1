package com.llz.demo4duixiang;

import java.util.Random;

public class Role {
    //游戏角色的javaBean类
    private String name;
    private int blood;

    //优化
    private char gender;
    private String face;
    String[] boyfaces = {"风流倜傥", "气宇轩昂", "相貌英俊", "五官端正", "相貌平平", "一塌糊涂", "面目狰狞"};
    String[] girlfaces = {"美奂绝伦", "沉鱼落雁", "亭亭玉立", "身材姣好", "相貌平平", "相貌简陋", "惨不忍睹"};


    public Role() {
    }

    public Role(String name, int blood, char gender) {
        this.name = name;
        this.blood = blood;
        this.gender = gender;
        setFace(gender);
    }

    public char getGender() {
        return gender;
    }

    public void setGender(char gender) {
        this.gender = gender;
    }

    public String getFace() {
        return face;
    }

    public void setFace(char gender) {
        //随机
        Random r = new Random();
        if (gender == '男') {
            int index = r.nextInt(boyfaces.length);
            this.face = boyfaces[index];
        } else if (gender == '女') {
            int index = r.nextInt(girlfaces.length);
            this.face = girlfaces[index];
        } else {
            this.face = "相貌平平";
        }
    }


    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public int getBlood() {
        return blood;
    }

    public void setBlood(int blood) {
        this.blood = blood;
    }

    //方法的调用者去攻击参数
    public void attack(Role role) {
        //计算造成的伤害  用随机数表示
        Random r = new Random();
        int hurt = r.nextInt(20) + 1;
        //修改一下被打的人的血量
        int remainBoold = role.getBlood() - hurt;
        //对剩余血量进行判断
        remainBoold = remainBoold < 0 ? 0 : remainBoold;
        role.setBlood(remainBoold);
        //this表示方法的调用者
        System.out.println(this.getName() + "攻击了" + role.getName() +
                hurt + "点伤害" + role.getName() + "还剩" + remainBoold + "点血");
    }

    //展示信息
    public void showRoleInfo() {
        System.out.println("姓名为："+getName());
        System.out.println("血量为："+getBlood());
        System.out.println("性别为："+getGender());
        System.out.println("外貌为"+getFace());
    }
}

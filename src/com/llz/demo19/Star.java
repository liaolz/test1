package com.llz.demo19;

public class Star implements Talent{
    private String name;

    public Star() {
    }

    public Star(String name) {
        this.name = name;
    }

    /**
     * 获取
     * @return name
     */
    public String getName() {
        return name;
    }

    /**
     * 设置
     * @param name
     */
    public void setName(String name) {
        this.name = name;
    }

    public String toString() {
        return "Star{name = " + name + "}";
    }

    @Override
    public String sing(String name) {
        System.out.println(this.name+"正在唱"+name);
        return "谢谢";
    }

    @Override
    public void dance(){
        System.out.println(this.name+"正在跳舞");
    }
}

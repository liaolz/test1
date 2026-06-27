package com.llz.demo10jihe2;

public class Student01 implements Comparable<Student01>{
    private String name;
    private int age;
    private int Chinese;
    private int Math;
    private int English;

    public Student01() {
    }

    public Student01(String name, int age, int Chinese, int Math, int English) {
        this.name = name;
        this.age = age;
        this.Chinese = Chinese;
        this.Math = Math;
        this.English = English;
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

    /**
     * 获取
     * @return age
     */
    public int getAge() {
        return age;
    }

    /**
     * 设置
     * @param age
     */
    public void setAge(int age) {
        this.age = age;
    }

    /**
     * 获取
     * @return Chinese
     */
    public int getChinese() {
        return Chinese;
    }

    /**
     * 设置
     * @param Chinese
     */
    public void setChinese(int Chinese) {
        this.Chinese = Chinese;
    }

    /**
     * 获取
     * @return Math
     */
    public int getMath() {
        return Math;
    }

    /**
     * 设置
     * @param Math
     */
    public void setMath(int Math) {
        this.Math = Math;
    }

    /**
     * 获取
     * @return English
     */
    public int getEnglish() {
        return English;
    }

    /**
     * 设置
     * @param English
     */
    public void setEnglish(int English) {
        this.English = English;
    }

    public String toString() {
        return "Student01{name = " + name + ", age = " + age + ", Chinese = " + Chinese + ", Math = " + Math + ", English = " + English +", 总分"+getTotalScore() +"}";
    }

    @Override
    public int compareTo(Student01 o) {
        //比较的规则
        int i=this.getTotalScore()-o.getTotalScore();
        i=i==0?i=this.getChinese()-o.getChinese():i;
        i=i==0?i=this.getMath()-o.getMath():i;
        //i=i==0?i=this.getEnglish()-o.getEnglish():i;
        i=i==0?i=this.getAge()-o.getAge():i;
        i=i==0?i=this.getName().compareTo(o.getName()):i;
        return i;

    }

    public int getTotalScore(){
        return Chinese+Math+English;
    }
}

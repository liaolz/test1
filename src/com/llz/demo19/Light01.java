package com.llz.demo19;

public enum Light01 {
    RED("红"),GREEN("绿"),YELLOW("黄");
    private String name;

    Light01(String name) {
        this.name = name;
    }

    public String getName() {
        return name;
    }

    @Override
    public String toString() {
        return "Light01{" +
                "name='" + name + '\'' +
                '}';
    }
}

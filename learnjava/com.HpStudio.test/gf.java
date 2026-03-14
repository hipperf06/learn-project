package com.HpStudio.test;

public class gf {
    private String name;
    private int age;

    public gf() {
        System.out.println("Hello, world!");
    }

    public gf(String name, int age) {
        this.name = name;
        this.age = age;
        System.out.println(name+" "+age);
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public int getAge() {
        return age;
    }

    public void setAge(int age) {
        this.age = age;
    }

    public void set() {
    }

    public void getName(String number) {
    }
}


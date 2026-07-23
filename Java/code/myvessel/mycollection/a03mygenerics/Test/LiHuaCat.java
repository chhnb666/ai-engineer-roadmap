package com.stu.mycollection.a03mygenerics.Test;

public class LiHuaCat extends Cat{
    public LiHuaCat(int age, String name) {
        super(age, name);
    }

    @Override
    public void eat(int a, String b) {
        System.out.println("一只叫" + b +"的，" + a +"岁的狸花猫，正在吃鱼");
    }
}

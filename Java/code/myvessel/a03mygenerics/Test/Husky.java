package com.stu.mycollection.a03mygenerics.Test;

public class Husky extends Dog{
    public Husky(int age, String name) {
        super(age, name);
    }

    @Override
    public void eat(int a, String b) {
        System.out.println("一只叫" + b +"的，" + a +"岁的哈士奇，正在吃骨头，边吃边拆家");
    }
}
